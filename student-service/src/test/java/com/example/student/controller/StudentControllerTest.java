package com.example.student.controller;

import com.example.student.dto.StudentCreateRequest;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class StudentControllerTest {

  @Autowired MockMvc mvc;
  @Autowired ObjectMapper om;

  @Test
  void createAndGetStudent() throws Exception {
    StudentCreateRequest req = new StudentCreateRequest();
    req.setStudentId("S2001");
    req.setStudentName("Aisha Khan");
    req.setGrade("5");
    req.setMobileNumber("+971500000001");
    req.setSchoolName("Skiply School");

    mvc.perform(post("/api/v1/students")
        .contentType(MediaType.APPLICATION_JSON)
        .content(om.writeValueAsString(req)))
      .andExpect(status().isCreated())
      .andExpect(jsonPath("$.studentId").value("S2001"));

    mvc.perform(get("/api/v1/students/S2001"))
      .andExpect(status().isOk())
      .andExpect(jsonPath("$.studentName").value("Aisha Khan"));
  }
}
