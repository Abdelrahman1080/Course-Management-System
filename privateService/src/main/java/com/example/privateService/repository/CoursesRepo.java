package com.example.privateService.repository;

import com.example.privateService.entity.Courses;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CoursesRepo extends JpaRepository<Courses, Long> {

    Courses findByName(String name);
}
