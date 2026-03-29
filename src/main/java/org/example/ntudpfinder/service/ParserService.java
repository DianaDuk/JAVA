package org.example.ntudpfinder.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.ntudpfinder.config.JsoupConfig;
import org.example.ntudpfinder.dto.CourseDto;
import org.example.ntudpfinder.mapper.CourseMapper;
import org.example.ntudpfinder.model.CachedResult;
import org.example.ntudpfinder.model.SearchLog;
import org.example.ntudpfinder.repository.CachedResultRepository;
import org.example.ntudpfinder.repository.SearchLogRepository;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class ParserService {

    private static final String SEARCH_URL =
            "https://do.nmu.org.ua/course/search.php?areaids=core_course-course&q=";

    private final SearchLogRepository searchLogRepository;
    private final CachedResultRepository cachedResultRepository;
    private final CourseMapper courseMapper;
    private final JsoupConfig jsoupConfig;

    @Transactional
    public List<CourseDto> search(String query) {
        String trimmed = query.trim();

        Optional<SearchLog> cached = searchLogRepository
                .findTopByQueryIgnoreCaseAndSearchedAtAfterOrderBySearchedAtDesc(
                        trimmed,
                        LocalDateTime.now().minusMinutes(jsoupConfig.getCacheTtlMinutes())
                );

        if (cached.isPresent()) {
            log.info("Cache hit for query: '{}'", trimmed);
            return cachedResultRepository.findBySearchLogId(cached.get().getId())
                    .stream()
                    .map(courseMapper::fromCachedResult)
                    .collect(Collectors.toList());
        }

        log.info("Fetching from NMU for query: '{}'", trimmed);
        List<CourseDto> results = fetchFromNmu(trimmed);

        saveToCache(trimmed, results);
        return results;
    }

    private List<CourseDto> fetchFromNmu(String query) {
        String url = SEARCH_URL + URLEncoder.encode(query, StandardCharsets.UTF_8);
        List<CourseDto> courses = new ArrayList<>();

        try {
            Document doc = Jsoup.connect(url)
                    .timeout(jsoupConfig.getTimeoutMs())
                    .userAgent("Mozilla/5.0 (compatible; NTUDPFinder/1.0)")
                    .get();

            Elements courseBoxes = doc.select("div.coursebox");

            for (Element box : courseBoxes) {
                CourseDto dto = parseBox(box);
                if (dto != null) {
                    courses.add(dto);
                }
            }
        } catch (IOException e) {
            log.error("Failed to fetch courses from NMU: {}", e.getMessage());
        }

        return courses;
    }

    private CourseDto parseBox(Element box) {
        try {
            String courseIdStr = box.attr("data-courseid");
            if (courseIdStr.isBlank()) return null;

            long courseId = Long.parseLong(courseIdStr);

            Element nameLink = box.selectFirst("h3.coursename a");
            if (nameLink == null) return null;

            String name = nameLink.text();
            String courseUrl = nameLink.attr("href");

            Element catElement = box.selectFirst("div.coursecat a");
            String category = (catElement != null) ? catElement.text() : "";

            Elements teacherLinks = box.select("ul.teachers li a");
            List<String> teachers = teacherLinks.stream()
                    .map(Element::text)
                    .collect(Collectors.toList());

            return CourseDto.builder()
                    .courseId(courseId)
                    .name(name)
                    .url(courseUrl)
                    .category(category)
                    .teachers(teachers)
                    .build();

        } catch (NumberFormatException e) {
            log.warn("Skipping course box due to invalid id: {}", e.getMessage());
            return null;
        }
    }

    private void saveToCache(String query, List<CourseDto> results) {
        SearchLog log = SearchLog.builder()
                .query(query)
                .searchedAt(LocalDateTime.now())
                .build();

        searchLogRepository.save(log);

        List<CachedResult> entities = results.stream()
                .map(dto -> {
                    CachedResult cr = courseMapper.toCachedResult(dto);
                    cr.setSearchLog(log);
                    return cr;
                })
                .collect(Collectors.toList());

        cachedResultRepository.saveAll(entities);
    }
}