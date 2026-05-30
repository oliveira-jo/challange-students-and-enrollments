package com.devjoliveira.enrollmentstudent.dto;

import java.time.LocalDate;

public record EnrollmentResponseDTO(
                Long id,
                Long enrollmentCode,
                String courseName,
                LocalDate startDate) {

        public EnrollmentResponseDTO(Long id, String courseName2, Long enrollmentCode2, LocalDate startDate2) {
                this(id, enrollmentCode2, courseName2, startDate2);
        }

}
