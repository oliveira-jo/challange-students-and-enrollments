package com.devjoliveira.enrollmentstudent.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record EnrollmentRequestDTO(

                @NotNull(message = "Enrollment code is required") Long enrollmentCode,

                @NotBlank(message = "Course name is required") String courseName,

                @NotBlank(message = "Start date is required") LocalDate startDate

) {

}