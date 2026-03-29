package org.example.ntudpfinder.service;

import lombok.RequiredArgsConstructor;
import org.example.ntudpfinder.dto.CourseDto;
import org.example.ntudpfinder.dto.SearchLogDto;
import org.example.ntudpfinder.mapper.SearchLogMapper;
import org.example.ntudpfinder.repository.SearchLogRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final ParserService parserService;
    private final SearchLogRepository searchLogRepository;
    private final SearchLogMapper searchLogMapper;

    public List<CourseDto> search(String query) {
        return parserService.search(query);
    }

    @Transactional(readOnly = true)
    public List<SearchLogDto> getRecentSearches() {
        return searchLogRepository.findTop10ByOrderBySearchedAtDesc()
                .stream()
                .map(searchLogMapper::toDto)
                .collect(Collectors.toList());
    }
}