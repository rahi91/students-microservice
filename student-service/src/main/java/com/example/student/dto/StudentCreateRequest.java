package com.example.student.dto;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

public class StudentCreateRequest {

  @NotBlank @Size(max = 32)
  private String studentId;

  @NotBlank @Size(max = 120)
  private String studentName;

  @NotBlank @Size(max = 20)
  private String grade;

  @NotBlank
  @Pattern(regexp = "^[0-9+\\- ]{7,20}$", message = "mobileNumber must be 7-20 digits (plus/-/space allowed)")
  private String mobileNumber;

  @NotBlank @Size(max = 120)
  private String schoolName;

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
