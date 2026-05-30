package com.devjoliveira.enrollmentstudent.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.devjoliveira.enrollmentstudent.dto.EnrollmentResponseDTO;
import com.devjoliveira.enrollmentstudent.dto.StudentRequestDTO;
import com.devjoliveira.enrollmentstudent.dto.StudentResponseDTO;
import com.devjoliveira.enrollmentstudent.service.StudentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/students")
public class StudentController {

  private final StudentService service;

  public StudentController(StudentService service) {
    this.service = service;
  }

  @GetMapping
  public ResponseEntity<Page<StudentResponseDTO>> findAll(Pageable pageable) {
    return ResponseEntity.ok().body(this.service.findAll(pageable));
  }

  @GetMapping("/{id}/enrollments")
  public ResponseEntity<List<EnrollmentResponseDTO>> findEnrollmentsByStudentId(@PathVariable Long id) {
    return ResponseEntity.ok().body(this.service.findEnrollmentsByStudentId(id));
  }

  @PostMapping
  public ResponseEntity<StudentResponseDTO> save(@RequestBody @Valid StudentRequestDTO request) {
    return ResponseEntity.ok().body(this.service.save(request));
  }

  @PutMapping("/{id}")
  public ResponseEntity<StudentResponseDTO> change(@PathVariable Long id,
      @RequestBody @Valid StudentRequestDTO request) {
    return ResponseEntity.ok().body(this.service.change(id, request));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id) {
    this.service.delete(id);
    return ResponseEntity.noContent().build();
  }

}
