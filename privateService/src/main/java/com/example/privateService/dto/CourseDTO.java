package com.example.privateService.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CourseDTO {
    private String name;
    private String description;
    private Long instructorId;
    private LocalDateTime RegistrationStartDate;
    private LocalDateTime RegistrationEndDate;
}
