package com.example.fee.client;

import com.example.fee.dto.StudentDto;
import com.example.fee.exception.NotFoundException;
import com.example.fee.exception.UpstreamServiceException;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

@Component
public class StudentClient {

  private final RestTemplate restTemplate;
  private final String baseUrl;

  public StudentClient(RestTemplate restTemplate,
                       @Value("${clients.student-service.base-url}") String baseUrl) {
    this.restTemplate = restTemplate;
    this.baseUrl = baseUrl;
  }

  @Retry(name = "studentService")
  @CircuitBreaker(name = "studentService", fallbackMethod = "fallback")
  public StudentDto getStudentOrThrow(String studentId) {
    try {
      ResponseEntity<StudentDto> resp =
          restTemplate.getForEntity(baseUrl + "/api/v1/students/{id}", StudentDto.class, studentId);

      if (resp.getBody() == null) {
        throw new UpstreamServiceException("Empty response from student-service");
      }
      return resp.getBody();

    } catch (HttpClientErrorException.NotFound e) {
      throw new NotFoundException("Student not found: " + studentId);
    } catch (Exception e) {
      throw new UpstreamServiceException("Failed calling student-service: " + e.getMessage());
    }
  }

  private StudentDto fallback(String studentId, Throwable t) {
    throw new UpstreamServiceException("student-service unavailable: " + t.getMessage());
  }
}
