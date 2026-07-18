package com.example.publicService.serviceImpl;

import com.example.publicService.dto.CourseDTO;
import com.example.publicService.entity.Courses;
import com.example.publicService.entity.Enrollment;
import com.example.publicService.entity.Student;
import com.example.publicService.repository.CoursesRepo;
import com.example.publicService.repository.EnrollmentRepo;
import com.example.publicService.service.CoursesService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class CoursesServiceImpl implements CoursesService {
    private final EnrollmentRepo enrollmentRepo;
    private final CoursesRepo courseRepo;
    @Override
    public String RegisterCourse(CourseDTO course, Student student) {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime registrationStartDate = course.getRegistrationStartDate();
        LocalDateTime registrationEndDate = course.getRegistrationEndDate();
        if (now.isBefore(registrationStartDate) || now.isAfter(registrationEndDate)) {
            return "Course registration is not open";
        }
        Enrollment enrollment = new Enrollment()   ;
        Courses courseEntity=courseRepo.findByName(course.getName());
        enrollment.setStudent(student);
        enrollment.setCourse(courseEntity);
        enrollmentRepo.save(enrollment);
        return "Course registered successfully";

    }

    @Override
    public CourseDTO getCourseById(Long id) {
       Optional<Courses> course = courseRepo.findById(id);
       if (course.isEmpty()) {
           return null;
       }
       return new CourseDTO(course.get().getName(), course.get().getDescription(), course.get().getInstructor().getId(), course.get().getRegistrationStartDate(), course.get().getRegistrationEndDate());
    }

    @Override
    public List<CourseDTO> getAllCourses() {
        List<Courses> courses = courseRepo.findAll();
        return courses.stream()
                .map(course -> new CourseDTO(course.getName(), course.getDescription(), course.getInstructor().getId(), course.getRegistrationStartDate(), course.getRegistrationEndDate()))
                .toList();
    }

    @Override
    public List<Enrollment> getEnrollment(Long id) {
        return enrollmentRepo.findAllByCourseId(id);
    }

}
