package com.example.fee.controller;

import com.example.fee.dto.ReceiptResponse;
import com.example.fee.service.FeeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/receipts")
public class ReceiptController {

  private final FeeService feeService;

  public ReceiptController(FeeService feeService) {
    this.feeService = feeService;
  }

  @GetMapping("/{referenceNumber}")
  public ReceiptResponse getByReference(@PathVariable String referenceNumber) {
    return feeService.getByReference(referenceNumber);
  }

  @GetMapping
  public List<ReceiptResponse> getByStudent(@RequestParam String studentId) {
    return feeService.getByStudent(studentId);
  }
}
