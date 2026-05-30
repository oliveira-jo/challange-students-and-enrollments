package com.devjoliveira.enrollmentstudent.mapper;

import java.util.List;

import org.springframework.stereotype.Component;

import com.devjoliveira.enrollmentstudent.domain.Enrollment;
import com.devjoliveira.enrollmentstudent.domain.Student;
import com.devjoliveira.enrollmentstudent.dto.EnrollmentResponseDTO;
import com.devjoliveira.enrollmentstudent.dto.StudentRequestDTO;
import com.devjoliveira.enrollmentstudent.dto.StudentResponseDTO;

@Component
public class StudentMapper {

  public Student toEntity(StudentRequestDTO request) {

    Student student = new Student();
    student.setName(request.name());
    student.setBirthDate(request.birthDate());
    student.setPhone(request.phone());

    student.getEnrollments().clear();
    List<Enrollment> enrollments = request.enrollments().stream().map(e -> {
      Enrollment enrollment = new Enrollment();
      enrollment.setCourseName(e.courseName());
      enrollment.setEnrollmentCode(e.enrollmentCode());
      enrollment.setStartDate(e.startDate());
      enrollment.setStudent(student);
      return enrollment;
    }).toList();

    student.getEnrollments().addAll(enrollments);
    return student;
  }

  public StudentResponseDTO toDTO(Student student) {

    List<EnrollmentResponseDTO> enrollmentDTOS = student.getEnrollments().stream().map(e -> {
      return new EnrollmentResponseDTO(e.getId(), e.getCourseName(), e.getEnrollmentCode(), e.getStartDate());
    }).toList();

    return new StudentResponseDTO(student.getId(), student.getName(), student.getBirthDate(), student.getPhone(),
        enrollmentDTOS);

  }

}
