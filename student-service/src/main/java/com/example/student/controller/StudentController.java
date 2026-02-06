package com.example.student.controller;

import com.example.student.dto.StudentCreateRequest;
import com.example.student.dto.StudentResponse;
import com.example.student.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/api/v1/students")
public class StudentController {

  private final StudentService studentService;

  public StudentController(StudentService studentService) {
    this.studentService = studentService;
  }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public StudentResponse create(@Valid @RequestBody StudentCreateRequest req) {
    return studentService.create(req);
  }

  @GetMapping("/{studentId}")
  public StudentResponse get(@PathVariable String studentId) {
    return studentService.getById(studentId);
  }
}
