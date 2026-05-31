package com.devjoliveira.enrollmentstudent.dto;

import java.time.LocalDate;

public record EnrollmentResponseDTO(
                Long id,
                Long enrollmentCode,
                String courseName,
                LocalDate startDate) {

        public EnrollmentResponseDTO(Long id, String courseName, Long enrollmentCode, LocalDate startDate) {
                this(id, enrollmentCode, courseName, startDate);
        }

}
