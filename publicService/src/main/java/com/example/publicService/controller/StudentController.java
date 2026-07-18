package com.example.publicService.controller;

import com.example.publicService.dto.CourseDTO;
import com.example.publicService.dto.LoginDTO;
import com.example.publicService.dto.RegisterStudentDTO;
import com.example.publicService.dto.StudentDTO;
import com.example.publicService.entity.Enrollment;
import com.example.publicService.entity.Student;
import com.example.publicService.service.CoursesService;
import com.example.publicService.service.StudentService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;
    private final CoursesService coursesService;

    @PostMapping("/registerStudent")
    public String RegisterStudent(@RequestBody RegisterStudentDTO student) {
        return studentService.RegisterStudent(student);
    }
    @PostMapping("/loginStudent")
    public String loginStudent(@RequestBody LoginDTO student, HttpSession session) {
        Student studentEntity = studentService.getStudentByEmail(student.getEmail());
        if (studentEntity == null) {
            return "Student not found";
        }
        if (!studentEntity.getPassword().equals(student.getPassword())) {
            return "Invalid password";
        }
        session.setAttribute("student", studentEntity);
        return "Login successful";
    }

    @PostMapping("/registerCourse")
    public String RegisterCourse(@RequestBody CourseDTO course, HttpSession session) {
        Student studentId = (Student) session.getAttribute("student");
        if (studentId == null) {
            return "Unauthorized";
        }

        return coursesService.RegisterCourse(course, studentId);
    }

    @GetMapping("/getStudentById/{id}")
    public StudentDTO getStudentById(@PathVariable Long id) {
        return studentService.getStudentById(id);
    }
    @GetMapping("/getAllStudents")
    public List<StudentDTO> getAllStudents() {
        return studentService.getAllStudents();
    }
    //Get Enrollment
    @GetMapping("/getEnrollment/{id}")
    public List<Enrollment> getEnrollment(HttpSession session) {
        Student studentEntity = (Student) session.getAttribute("student");

        return studentService.getEnrollment(studentEntity.getId());
    }


}
