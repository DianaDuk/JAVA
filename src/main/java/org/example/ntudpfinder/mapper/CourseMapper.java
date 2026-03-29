package org.example.ntudpfinder.mapper;

import org.example.ntudpfinder.dto.CourseDto;
import org.example.ntudpfinder.dto.UserCourseDto;
import org.example.ntudpfinder.model.CachedResult;
import org.example.ntudpfinder.model.UserCourse;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@Component
public class CourseMapper {

    private static final String TEACHER_DELIMITER = ";;";

    public CourseDto fromCachedResult(CachedResult entity) {
        return CourseDto.builder()
                .courseId(entity.getCourseId())
                .name(entity.getCourseName())
                .url(entity.getCourseUrl())
                .category(entity.getCategory())
                .teachers(splitTeachers(entity.getTeachers()))
                .build();
    }

    public CachedResult toCachedResult(CourseDto dto) {
        return CachedResult.builder()
                .courseId(dto.getCourseId())
                .courseName(dto.getName())
                .courseUrl(dto.getUrl())
                .category(dto.getCategory())
                .teachers(joinTeachers(dto.getTeachers()))
                .build();
    }

    public UserCourseDto fromUserCourse(UserCourse entity) {
        return UserCourseDto.builder()
                .id(entity.getId())
                .courseId(entity.getCourseId())
                .name(entity.getCourseName())
                .url(entity.getCourseUrl())
                .category(entity.getCategory())
                .teachers(entity.getTeachers())
                .addedAt(entity.getAddedAt())
                .build();
    }

    public String joinTeachers(List<String> teachers) {
        if (teachers == null || teachers.isEmpty()) return "";
        return String.join(TEACHER_DELIMITER, teachers);
    }

    private List<String> splitTeachers(String teachers) {
        if (teachers == null || teachers.isBlank()) return Collections.emptyList();
        return Arrays.asList(teachers.split(TEACHER_DELIMITER));
    }
}