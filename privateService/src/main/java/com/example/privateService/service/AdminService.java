package com.example.privateService.service;

import com.example.privateService.dto.CourseDTO;
import com.example.privateService.dto.LoginDTO;
import com.example.privateService.dto.RegisterAdminDTO;
import com.example.privateService.entity.Admin;
import jakarta.servlet.http.HttpSession;

public interface AdminService {
    //login and registeation
    String login(LoginDTO loginDTO, HttpSession session);
    String register(RegisterAdminDTO admin, HttpSession session);

    CourseDTO createCourse(CourseDTO course, HttpSession session);
    CourseDTO updateCourse(CourseDTO course,HttpSession session);
    CourseDTO deleteCourse(Long courseId,HttpSession session);
    String AssignInstructorToCourse(Long courseId, Long instructorId,HttpSession session);
    String deleteInstructor(Long instructorId,HttpSession session);
    String deleteStudent(Long studentId,HttpSession session);

}
