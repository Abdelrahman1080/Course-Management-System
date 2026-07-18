package com.example.publicService.service;

import com.example.publicService.dto.InstructorDTO;
import com.example.publicService.dto.RegisterInstructorDTO;

import java.util.List;

public interface InstructorService {
    String RegisterInstructor(RegisterInstructorDTO instructor);
    InstructorDTO getInstructorById(Long id);
    List<InstructorDTO> getAllInstructors();
    String updateInstructor(InstructorDTO instructor);
    String deleteInstructor(Long id);
}
