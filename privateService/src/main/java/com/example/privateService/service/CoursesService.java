package com.example.privateService.service;

import com.example.privateService.dto.CourseDTO;

import java.util.List;

public interface CoursesService {
    CourseDTO getCourseById(Long id);
    List<CourseDTO> getAllCourses();
}
