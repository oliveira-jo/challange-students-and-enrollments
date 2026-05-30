package com.devjoliveira.enrollmentstudent.dto;

import java.time.LocalDate;
import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record StudentRequestDTO(

                @NotBlank(message = "Name is required") String name,

                @NotBlank(message = "Phone is required") String phone,

                @NotNull(message = "Birth date is required") LocalDate birthDate,

                List<EnrollmentRequestDTO> enrollments

) {

}
