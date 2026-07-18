package com.example.publicService.repository;

import com.example.publicService.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepo extends JpaRepository<Student, Long> {
    Student findByEmail(String email);
}
