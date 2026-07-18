package com.example.publicService.serviceImpl;

import com.example.publicService.dto.RegisterStudentDTO;
import com.example.publicService.dto.StudentDTO;
import com.example.publicService.entity.Enrollment;
import com.example.publicService.entity.Student;
import com.example.publicService.repository.EnrollmentRepo;
import com.example.publicService.repository.StudentRepo;
import com.example.publicService.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@RequiredArgsConstructor
@Service
public class StudentServiceImpl implements StudentService {
    private final StudentRepo studentRepo;
    private final EnrollmentRepo enrollmentRepo;
    @Override
    public String RegisterStudent(RegisterStudentDTO student) {
        Student studentEntity =new Student();
        studentEntity.setEmail(student.getEmail());
        studentEntity.setPassword(student.getPassword());
        studentEntity.setName(student.getName());
        studentEntity.setMajor(student.getMajor());
        studentRepo.save(studentEntity);

        return "Student registered successfully";
    }

    @Override
    public StudentDTO getStudentById(Long id) {
        Student student = studentRepo.findById(id).orElse(null);
        if (student == null) {
            return null;
        }
        return new StudentDTO(student.getEmail(), student.getName(), student.getMajor());
    }

    @Override
    public List<StudentDTO> getAllStudents() {
        List<Student> students = studentRepo.findAll();
        return students.stream()
                .map(student -> new StudentDTO(student.getEmail(), student.getName(), student.getMajor()))
                .toList();
    }

    @Override
    public String updateStudent(StudentDTO student) {
        Student studentEntity = studentRepo.findByEmail(student.getEmail());
        if (studentEntity == null) {
            return "Student not found";
        }
        studentEntity.setName(student.getName());
        studentEntity.setMajor(student.getMajor());
        studentRepo.save(studentEntity);
        return "Student updated successfully";
    }

    @Override
    public String deleteStudent(Long id) {
        Student student = studentRepo.findById(id).orElse(null);
        if    (student == null) {
            return "Student not found";
        }
        studentRepo.delete(student);
        return "Student deleted successfully";
    }

    @Override
    public Student getStudentByEmail(String email) {
        return studentRepo.findByEmail(email);
    }

    @Override
    public List<Enrollment> getEnrollment(Long id) {
        return enrollmentRepo.findAllByStudentId(id);
    }
}
