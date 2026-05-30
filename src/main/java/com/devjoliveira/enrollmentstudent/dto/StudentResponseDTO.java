package com.devjoliveira.enrollmentstudent.dto;

import java.time.LocalDate;
import java.util.List;

public record StudentResponseDTO(
    Long id,
    String name,
    String phone,
    String birthDate,
    List<EnrollmentResponseDTO> enrollments) {

  public StudentResponseDTO(Long id, String name, LocalDate birthDate, String phone,
      List<EnrollmentResponseDTO> enrollments) {
    this(id, name, phone, birthDate.toString(), enrollments);
  }

}
