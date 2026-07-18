package com.example.privateService.controller;

import com.example.privateService.dto.CourseDTO;
import com.example.privateService.dto.LoginDTO;
import com.example.privateService.dto.RegisterAdminDTO;
import com.example.privateService.service.AdminService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {
    private final AdminService adminService;

    @PostMapping("/login")
    public String login(@RequestBody LoginDTO loginDTO, HttpSession session) {
        return adminService.login(loginDTO, session);
    }

    @PostMapping("/register")
    public String register(@RequestBody RegisterAdminDTO admin, HttpSession session) {
        return adminService.register(admin, session);
    }


    @PostMapping("/createCourse")
    public CourseDTO createCourse(@RequestBody CourseDTO course, HttpSession session) {
        return adminService.createCourse(course, session);
    }

    @PutMapping("/updateCourse")
    public CourseDTO updateCourse(@RequestBody CourseDTO course, HttpSession session) {
        return adminService.updateCourse(course, session);
    }

    @DeleteMapping("/deleteCourse")
    public CourseDTO deleteCourse(@RequestParam Long courseId, HttpSession session) {
        return adminService.deleteCourse(courseId, session);
    }

    @PutMapping("/assignInstructorToCourse")
    public String assignInstructorToCourse(@RequestParam Long courseId, @RequestParam Long instructorId, HttpSession session) {
        return adminService.AssignInstructorToCourse(courseId, instructorId, session);
    }

    @DeleteMapping("/deleteInstructor")
    public String deleteInstructor(@RequestParam Long instructorId, HttpSession session) {
        return adminService.deleteInstructor(instructorId, session);
    }

    @DeleteMapping("/deleteStudent")
    public String deleteStudent(@RequestParam Long studentId, HttpSession session) {
        return adminService.deleteStudent(studentId, session);
    }





}
