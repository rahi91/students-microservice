package com.example.fee.service;

import com.example.fee.client.StudentClient;
import com.example.fee.dto.CollectFeeRequest;
import com.example.fee.dto.StudentDto;
import com.example.fee.entity.Receipt;
import com.example.fee.repository.ReceiptRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class FeeServiceTest {

  @Test
  void collectFeeCreatesReceipt() {
    ReceiptRepository repo = Mockito.mock(ReceiptRepository.class);
    StudentClient client = Mockito.mock(StudentClient.class);

    StudentDto student = new StudentDto();
    student.setStudentId("S1001");
    student.setStudentName("Sharaf");
    student.setGrade("3");
    student.setSchoolName("Skiply");
    student.setMobileNumber("+9715");

    Mockito.when(client.getStudentOrThrow("S1001")).thenReturn(student);

    Mockito.when(repo.save(Mockito.any(Receipt.class))).thenAnswer(inv -> {
      Receipt r = (Receipt) inv.getArgument(0);
      r.setId(1L);
      return r;
    });

    FeeService svc = new FeeService(repo, client);

    CollectFeeRequest req = new CollectFeeRequest();
    req.setStudentId("S1001");
    req.setAmount(new BigDecimal("10.00"));
    req.setPaymentMethod("CARD");
    req.setCurrency("AED");

    ReceiptResponse resp = svc.collectFee(req);

    assertEquals(Long.valueOf(1L), resp.getId());
    assertEquals("S1001", resp.getStudentId());
    assertEquals("AED", resp.getCurrency());
    assertNotNull(resp.getReferenceNumber());
  }
}
