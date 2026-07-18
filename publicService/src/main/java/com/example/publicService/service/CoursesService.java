package com.example.publicService.service;

import com.example.publicService.dto.CourseDTO;
import com.example.publicService.entity.Enrollment;
import com.example.publicService.entity.Student;

import java.util.List;

public interface CoursesService {
    String RegisterCourse(CourseDTO course, Student student);
    CourseDTO getCourseById(Long id);
    List<CourseDTO> getAllCourses();
    List<Enrollment> getEnrollment(Long id);
}
