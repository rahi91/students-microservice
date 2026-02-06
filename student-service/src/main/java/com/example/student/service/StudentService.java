package com.example.student.service;

import com.example.student.dto.StudentCreateRequest;
import com.example.student.dto.StudentResponse;
import com.example.student.entity.Student;
import com.example.student.exception.NotFoundException;
import com.example.student.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class StudentService {

  private final StudentRepository repo;

  public StudentService(StudentRepository repo) {
    this.repo = repo;
  }

  @Transactional
  public StudentResponse create(StudentCreateRequest req) {
    Student s = new Student(req.getStudentId(), req.getStudentName(), req.getGrade(),
        req.getMobileNumber(), req.getSchoolName());
    Student saved = repo.save(s);
    return toResponse(saved);
  }

  @Transactional(readOnly = true)
  public StudentResponse getById(String studentId) {
    Student s = repo.findById(studentId).orElseThrow(() -> new NotFoundException("Student not found: " + studentId));
    return toResponse(s);
  }

  private StudentResponse toResponse(Student s) {
    return new StudentResponse(s.getStudentId(), s.getStudentName(), s.getGrade(), s.getMobileNumber(), s.getSchoolName());
  }
}
