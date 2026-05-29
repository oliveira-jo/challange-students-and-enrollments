package com.devjoliveira.enrollmentstudent.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.devjoliveira.enrollmentstudent.domain.Enrollment;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {

}
