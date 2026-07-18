package com.example.privateService.serviceImpl;

import com.example.privateService.dto.CourseDTO;
import com.example.privateService.dto.LoginDTO;
import com.example.privateService.dto.RegisterAdminDTO;
import com.example.privateService.entity.Admin;
import com.example.privateService.entity.Courses;
import com.example.privateService.repository.AdminRepo;
import com.example.privateService.repository.CoursesRepo;
import com.example.privateService.repository.InstructorRepo;
import com.example.privateService.service.AdminService;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

@RequiredArgsConstructor
@Service
public class AdminServiceImpl implements AdminService {
    private final CoursesRepo courseRepo;
    private final InstructorRepo instructorRepo;
    private final AdminRepo studentRepo;


    @Override
    public String login(@RequestBody LoginDTO loginDTO, HttpSession session) {
        if(studentRepo.findByEmail(loginDTO.getEmail())!=null){

            session.setAttribute("admin", studentRepo.findByEmail(loginDTO.getEmail()));
            return "admin registered";
        }
        return "Invalid credentials";
    }


    @Override
    public String register(RegisterAdminDTO admin, HttpSession session) {
        Admin adminEntity = new Admin();
        adminEntity.setEmail(admin.getEmail());
        adminEntity.setPassword(admin.getPassword());
        studentRepo.save(adminEntity);
        session.setAttribute("admin", adminEntity);
        return "admin registered";


    }

    @Override
    public CourseDTO createCourse(CourseDTO course, HttpSession session) {
        Admin admin = (Admin) session.getAttribute("admin");
         if(admin == null) {
             return null;
         }
         Courses courses = new Courses();
         course.setName(course.getName());
         course.setDescription(course.getDescription());
         course.setRegistrationStartDate(course.getRegistrationStartDate());
         course.setRegistrationEndDate(course.getRegistrationEndDate());
         courseRepo.save(courses);
         return course;
    }

    @Override
    public CourseDTO updateCourse(CourseDTO course, HttpSession session) {
        Admin admin = (Admin) session.getAttribute("admin");
        if(admin == null) {
            return null;
        }
        Courses courses = courseRepo.findByName(course.getName());
        course.setName(course.getName());
        course.setDescription(course.getDescription());
        course.setRegistrationStartDate(course.getRegistrationStartDate());
        course.setRegistrationEndDate(course.getRegistrationEndDate());
        courseRepo.save(courses);
        return course;

    }

    @Override
    public CourseDTO deleteCourse(Long courseId, HttpSession session) {
        Admin admin = (Admin) session.getAttribute("admin");
        if(admin == null) {
            return null;
        }
        courseRepo.delete(courseRepo.findById(courseId).orElse(null));
        return null;
    }

    @Override
    public String AssignInstructorToCourse(Long courseId, Long instructorId, HttpSession session) {
        Admin admin = (Admin) session.getAttribute("admin");
        if(admin == null) {
            return null;
        }
        Courses courses = courseRepo.findById(courseId).orElse(null);
        courses.setInstructor(instructorRepo.findById(instructorId).orElse(null));
        courseRepo.save(courses);

        return " instructor assigned to course";
    }

    @Override
    public String deleteInstructor(Long instructorId, HttpSession session) {
        Admin admin = (Admin) session.getAttribute("admin");
        if(admin == null) {
            return null;
        }
        instructorRepo.delete(instructorRepo.findById(instructorId).orElse(null));
        return " instructor deleted";
    }

    @Override
    public String deleteStudent(Long studentId, HttpSession session) {
        Admin admin = (Admin) session.getAttribute("admin");
        if(admin == null) {
            return null;
        }
        studentRepo.delete(studentRepo.findById(studentId).orElse(null));
        return " student deleted";
    }




}
