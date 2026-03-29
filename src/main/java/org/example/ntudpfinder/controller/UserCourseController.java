package org.example.ntudpfinder.controller;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.example.ntudpfinder.dto.AddCourseRequest;
import org.example.ntudpfinder.dto.UserCourseDto;
import org.example.ntudpfinder.service.UserCourseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/my-courses")
@RequiredArgsConstructor
public class UserCourseController {

    private final UserCourseService userCourseService;

    @GetMapping
    public List<UserCourseDto> getMyCourses(HttpSession session) {
        return userCourseService.getMyCourses(session.getId());
    }

    @PostMapping
    public ResponseEntity<Map<String, String>> addCourse(@RequestBody AddCourseRequest request,
                                                         HttpSession session) {
        userCourseService.addCourse(session.getId(), request);
        return ResponseEntity.ok(Map.of("status", "added"));
    }

    @DeleteMapping("/{courseId}")
    public ResponseEntity<Map<String, String>> removeCourse(@PathVariable Long courseId,
                                                            HttpSession session) {
        userCourseService.removeCourse(session.getId(), courseId);
        return ResponseEntity.ok(Map.of("status", "removed"));
    }

    @GetMapping("/count")
    public Map<String, Long> count(HttpSession session) {
        return Map.of("count", userCourseService.countMyCourses(session.getId()));
    }
}