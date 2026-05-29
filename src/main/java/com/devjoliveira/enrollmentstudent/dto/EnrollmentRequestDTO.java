package com.devjoliveira.enrollmentstudent.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record EnrollmentRequestDTO(

                @NotNull(message = "Enrollment code is required") Long enrollmentCode,

                @NotBlank(message = "Course name is required") String courseName,

                @NotBlank(message = "Start date is required") String startDate,

                @NotBlank(message = "End date is required") String endDate,

                @NotNull(message = "Student ID is required") Long studentId) {

}
