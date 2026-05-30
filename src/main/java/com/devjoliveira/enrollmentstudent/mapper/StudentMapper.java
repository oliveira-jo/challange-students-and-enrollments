package com.devjoliveira.enrollmentstudent.mapper;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.devjoliveira.enrollmentstudent.domain.Enrollment;
import com.devjoliveira.enrollmentstudent.domain.Student;
import com.devjoliveira.enrollmentstudent.dto.EnrollmentRequestDTO;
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

    List<Enrollment> list = new ArrayList<Enrollment>();
    for (EnrollmentRequestDTO enrollment : request.enrollments()) {
      Enrollment entity = new Enrollment();
      entity.setCourseName(enrollment.courseName());
      entity.setEnrollmentCode(enrollment.enrollmentCode());
      entity.setStartDate(enrollment.startDate());
      entity.setStudent(student);
      list.add(entity);
    }

    student.getEnrollments().addAll(list);

    return student;
  }

  public StudentResponseDTO toDTO(Student student) {

    List<EnrollmentResponseDTO> enrollments = new ArrayList<EnrollmentResponseDTO>();

    for (Enrollment enrollment : student.getEnrollments()) {

      EnrollmentResponseDTO dto = new EnrollmentResponseDTO(
          enrollment.getId(),
          enrollment.getCourseName(),
          enrollment.getEnrollmentCode(),
          enrollment.getStartDate());

      enrollments.add(dto);

    }

    StudentResponseDTO studentResponseDTO = new StudentResponseDTO(
        student.getId(),
        student.getName(),
        student.getBirthDate(),
        student.getPhone(),
        enrollments);

    return studentResponseDTO;

  }

}
