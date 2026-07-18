package com.example.privateService.controller;

import com.example.privateService.dto.CourseDTO;
import com.example.privateService.service.CoursesService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class CourseController {
    private final CoursesService coursesService;
    @GetMapping("/getCourseById/{id}")
    public CourseDTO getCourseById(@PathVariable Long id) {
        return coursesService.getCourseById(id);
    }
    @GetMapping("/getAllCourses")
    public List<CourseDTO> getAllCourses() {
        return coursesService.getAllCourses();
    }
}
