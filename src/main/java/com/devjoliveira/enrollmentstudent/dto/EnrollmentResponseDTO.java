package com.devjoliveira.enrollmentstudent.dto;

public record EnrollmentResponseDTO(
        Long id,
        Long enrollmentCode,
        String courseName,
        String startDate,
        StudentRequestDTO studentDTO,
        String createdAt,
        String updatedAt) {

}
