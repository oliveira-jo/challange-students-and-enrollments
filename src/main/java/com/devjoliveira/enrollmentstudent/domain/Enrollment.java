package com.devjoliveira.enrollmentstudent.domain;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;

@Entity
@Table(name = "tb_enrollments")
public class Enrollment {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "enrollment_code")
  private Long enrollmentCode;

  @Column(name = "course_name")
  private String courseName;

  @Column(name = "start_date")
  private LocalDate startDate;

  @Column(name = "create_at")
  private LocalDateTime createAt;

  @Column(name = "update_at")
  private LocalDateTime updateAt;

  @ManyToOne
  @JoinColumn(name = "student_id")
  private Student student;

  public Enrollment() {
  }

  public Enrollment(Long id, Long enrollmentCode, String courseName, LocalDate startDate, Student student) {
    this.id = id;
    this.enrollmentCode = enrollmentCode;
    this.courseName = courseName;
    this.startDate = startDate;
    this.student = student;
  }

  @PrePersist
  public void prePersist() {
    createAt = LocalDateTime.now();
  }

  @PreUpdate
  public void preUpdate() {
    updateAt = LocalDateTime.now();
  }

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public Long getEnrollmentCode() {
    return enrollmentCode;
  }

  public void setEnrollmentCode(Long enrollmentCode) {
    this.enrollmentCode = enrollmentCode;
  }

  public String getCourseName() {
    return courseName;
  }

  public void setCourseName(String courseName) {
    this.courseName = courseName;
  }

  public LocalDate getStartDate() {
    return startDate;
  }

  public void setStartDate(LocalDate startDate) {
    this.startDate = startDate;
  }

  public LocalDateTime getCreateAt() {
    return createAt;
  }

  public LocalDateTime getUpdateAt() {
    return updateAt;
  }

  public Student getStudent() {
    return student;
  }

  public void setStudent(Student student) {
    this.student = student;
  }

  @Override
  public int hashCode() {
    final int prime = 31;
    int result = 1;
    result = prime * result + ((id == null) ? 0 : id.hashCode());
    return result;
  }

  @Override
  public boolean equals(Object obj) {
    if (this == obj)
      return true;
    if (obj == null)
      return false;
    if (getClass() != obj.getClass())
      return false;
    Enrollment other = (Enrollment) obj;
    if (id == null) {
      if (other.id != null)
        return false;
    } else if (!id.equals(other.id))
      return false;
    return true;
  }

}
