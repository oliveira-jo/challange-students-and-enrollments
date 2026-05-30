package com.devjoliveira.enrollmentstudent.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.devjoliveira.enrollmentstudent.domain.Enrollment;
import com.devjoliveira.enrollmentstudent.domain.Student;
import com.devjoliveira.enrollmentstudent.dto.EnrollmentRequestDTO;
import com.devjoliveira.enrollmentstudent.dto.EnrollmentResponseDTO;
import com.devjoliveira.enrollmentstudent.dto.StudentRequestDTO;
import com.devjoliveira.enrollmentstudent.dto.StudentResponseDTO;
import com.devjoliveira.enrollmentstudent.mapper.StudentMapper;
import com.devjoliveira.enrollmentstudent.repository.StudentRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class StudentService {

  private final StudentRepository repository;
  private final StudentMapper mapper;

  public StudentService(StudentRepository repository, StudentMapper mapper) {
    this.repository = repository;
    this.mapper = mapper;
  }

  @Transactional(readOnly = true)
  public Page<StudentResponseDTO> findAll(Pageable pageable) {
    return this.repository.findAll(pageable).map(this.mapper::toDTO);
  }

  @Transactional(readOnly = true)
  public List<EnrollmentResponseDTO> findEnrollmentsByStudentId(Long id) {
    var entity = this.repository.findById(id).orElseThrow(() -> new EntityNotFoundException("Student not found"));
    return entity.getEnrollments().stream().map(e -> {
      return new EnrollmentResponseDTO(e.getId(), e.getCourseName(), e.getEnrollmentCode(), e.getStartDate());
    }).toList();
  }

  @Transactional
  public StudentResponseDTO save(StudentRequestDTO request) {
    Student entity = this.mapper.toEntity(request);
    return this.mapper.toDTO(this.repository.save(entity));
  }

  @Transactional
  public StudentResponseDTO change(Long id, StudentRequestDTO request) {
    var entity = this.repository.findById(id).orElseThrow(() -> new EntityNotFoundException("Student not found"));
    entity.setName(request.name());
    entity.setBirthDate(request.birthDate());
    entity.setPhone(request.phone());
    entity.getEnrollments().clear();
    List<Enrollment> enrollments = new ArrayList<>();
    if (request.enrollments() != null) {
      for (EnrollmentRequestDTO enrollmentRequest : request.enrollments()) {
        Enrollment enrollment = new Enrollment();
        enrollment.setCourseName(enrollmentRequest.courseName());
        enrollment.setEnrollmentCode(enrollmentRequest.enrollmentCode());
        enrollment.setStartDate(enrollmentRequest.startDate());
        enrollment.setStudent(entity);
        enrollments.add(enrollment);
      }
    }
    entity.getEnrollments().addAll(enrollments);
    return this.mapper.toDTO(this.repository.save(entity));
  }

  @Transactional
  public void delete(Long id) {
    if (!this.repository.existsById(id))
      throw new EntityNotFoundException("Student not found");

    this.repository.deleteById(id);
  }

}
