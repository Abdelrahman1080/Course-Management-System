package com.example.publicService.service;

import com.example.publicService.dto.RegisterStudentDTO;
import com.example.publicService.dto.StudentDTO;
import com.example.publicService.entity.Enrollment;
import com.example.publicService.entity.Student;

import java.util.List;

public interface StudentService {
    String RegisterStudent(RegisterStudentDTO student);
    StudentDTO getStudentById(Long id);
    List<StudentDTO> getAllStudents();
    String updateStudent(StudentDTO student);
    String deleteStudent(Long id);
    Student getStudentByEmail(String email);
    List<Enrollment> getEnrollment(Long id);
}
