package org.example.ntudpfinder.service;

import lombok.RequiredArgsConstructor;
import org.example.ntudpfinder.dto.AddCourseRequest;
import org.example.ntudpfinder.dto.UserCourseDto;
import org.example.ntudpfinder.mapper.CourseMapper;
import org.example.ntudpfinder.model.UserCourse;
import org.example.ntudpfinder.repository.UserCourseRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserCourseService {

    private final UserCourseRepository userCourseRepository;
    private final CourseMapper courseMapper;

    @Transactional(readOnly = true)
    public List<UserCourseDto> getMyCourses(String sessionId) {
        return userCourseRepository.findBySessionIdOrderByAddedAtDesc(sessionId)
                .stream()
                .map(courseMapper::fromUserCourse)
                .collect(Collectors.toList());
    }

    @Transactional
    public void addCourse(String sessionId, AddCourseRequest request) {
        boolean exists = userCourseRepository
                .findBySessionIdAndCourseId(sessionId, request.getCourseId())
                .isPresent();

        if (exists) return;

        UserCourse entity = UserCourse.builder()
                .sessionId(sessionId)
                .courseId(request.getCourseId())
                .courseName(request.getName())
                .courseUrl(request.getUrl())
                .category(request.getCategory())
                .teachers(request.getTeachers())
                .addedAt(LocalDateTime.now())
                .build();

        userCourseRepository.save(entity);
    }

    @Transactional
    public void removeCourse(String sessionId, Long courseId) {
        userCourseRepository.deleteBySessionIdAndCourseId(sessionId, courseId);
    }

    @Transactional(readOnly = true)
    public long countMyCourses(String sessionId) {
        return userCourseRepository.countBySessionId(sessionId);
    }
}