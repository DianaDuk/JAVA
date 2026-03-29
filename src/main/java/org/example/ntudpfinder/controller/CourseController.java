package org.example.ntudpfinder.controller;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.example.ntudpfinder.dto.CourseDto;
import org.example.ntudpfinder.service.CourseService;
import org.example.ntudpfinder.service.UserCourseService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;
    private final UserCourseService userCourseService;

    @GetMapping("/")
    public String index(Model model, HttpSession session) {
        model.addAttribute("recentSearches", courseService.getRecentSearches());
        model.addAttribute("myCoursesCount", userCourseService.countMyCourses(session.getId()));
        return "index";
    }

    @GetMapping("/search")
    public String search(@RequestParam(name = "q", defaultValue = "") String query,
                         Model model,
                         HttpSession session) {

        model.addAttribute("query", query);
        model.addAttribute("myCoursesCount", userCourseService.countMyCourses(session.getId()));

        if (query.isBlank()) {
            return "search";
        }

        List<CourseDto> results = courseService.search(query);
        model.addAttribute("results", results);
        model.addAttribute("resultCount", results.size());

        return "search";
    }

    @GetMapping("/my-courses")
    public String myCourses(Model model, HttpSession session) {
        model.addAttribute("courses", userCourseService.getMyCourses(session.getId()));
        model.addAttribute("myCoursesCount", userCourseService.countMyCourses(session.getId()));
        return "my-courses";
    }
}