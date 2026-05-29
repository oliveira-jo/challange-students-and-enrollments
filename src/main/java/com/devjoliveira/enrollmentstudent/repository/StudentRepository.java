package com.devjoliveira.enrollmentstudent.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.devjoliveira.enrollmentstudent.domain.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

}
