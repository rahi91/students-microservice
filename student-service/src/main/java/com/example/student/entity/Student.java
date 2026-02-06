package com.example.student.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

@Entity
@Table(name = "students")
public class Student {

  @Id
  @Column(length = 32)
  private String studentId;

  @NotBlank
  @Size(max = 120)
  @Column(nullable = false, length = 120)
  private String studentName;

  @NotBlank
  @Size(max = 20)
  @Column(nullable = false, length = 20)
  private String grade;

  @NotBlank
  @Pattern(regexp = "^[0-9+\\- ]{7,20}$", message = "mobileNumber must be 7-20 digits (plus/-/space allowed)")
  @Column(nullable = false, length = 20)
  private String mobileNumber;

  @NotBlank
  @Size(max = 120)
  @Column(nullable = false, length = 120)
  private String schoolName;

  public Student() {}

  public Student(String studentId, String studentName, String grade, String mobileNumber, String schoolName) {
    this.studentId = studentId;
    this.studentName = studentName;
    this.grade = grade;
    this.mobileNumber = mobileNumber;
    this.schoolName = schoolName;
  }

  public String getStudentId() { return studentId; }
  public void setStudentId(String studentId) { this.studentId = studentId; }

  public String getStudentName() { return studentName; }
  public void setStudentName(String studentName) { this.studentName = studentName; }

  public String getGrade() { return grade; }
  public void setGrade(String grade) { this.grade = grade; }

  public String getMobileNumber() { return mobileNumber; }
  public void setMobileNumber(String mobileNumber) { this.mobileNumber = mobileNumber; }

  public String getSchoolName() { return schoolName; }
  public void setSchoolName(String schoolName) { this.schoolName = schoolName; }
}
