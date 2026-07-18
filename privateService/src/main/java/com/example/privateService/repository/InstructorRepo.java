package com.example.privateService.repository;

import com.example.privateService.entity.Instructor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InstructorRepo extends JpaRepository<Instructor, Long>{
    Instructor findByEmail(String email);
}
