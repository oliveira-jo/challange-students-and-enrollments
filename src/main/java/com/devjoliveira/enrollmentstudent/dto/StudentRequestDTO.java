package com.devjoliveira.enrollmentstudent.dto;

import jakarta.validation.constraints.NotBlank;

public record StudentRequestDTO(

                @NotBlank(message = "Name is required") String name,

                @NotBlank(message = "Phone is required") String phone,

                @NotBlank(message = "Birth date is required") String birthDate) {

}
