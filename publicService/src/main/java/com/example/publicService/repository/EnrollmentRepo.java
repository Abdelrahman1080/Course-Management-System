package com.example.publicService.repository;

import com.example.publicService.entity.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EnrollmentRepo extends JpaRepository<Enrollment, Long> {
    List<Enrollment> findAllByStudentId(Long studentId);
    List<Enrollment> findAllByCourseId(Long courseId);
    List<Enrollment> findAllByStudentIdAndCourseId(Long studentId, Long courseId);
}
