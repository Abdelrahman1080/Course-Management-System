package com.example.privateService.serviceImpl;

import com.example.privateService.dto.CourseDTO;
import com.example.privateService.entity.Courses;
import com.example.privateService.repository.CoursesRepo;
import com.example.privateService.service.CoursesService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class CoursesServiceImpl implements CoursesService {
    private final CoursesRepo courseRepo;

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


}
