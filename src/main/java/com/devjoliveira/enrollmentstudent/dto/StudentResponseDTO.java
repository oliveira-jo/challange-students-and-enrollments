package com.devjoliveira.enrollmentstudent.dto;

import java.time.LocalDate;

public record StudentResponseDTO(
        Long id,
        String name,
        String phone,
        String birthDate,
        LocalDate createdAt,
        LocalDate updatedAt) {

}
