package com.example.publicService.repository;

import com.example.publicService.entity.Courses;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CoursesRepo extends JpaRepository<Courses, Long> {

    List<Courses> findByEnrollmentsStudentId(Long studentId);
    Courses findByName(String name);
}
