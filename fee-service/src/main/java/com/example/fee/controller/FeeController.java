package com.example.fee.controller;

import com.example.fee.dto.CollectFeeRequest;
import com.example.fee.dto.ReceiptResponse;
import com.example.fee.service.FeeService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/api/v1/fees")
public class FeeController {

  private final FeeService feeService;

  public FeeController(FeeService feeService) {
    this.feeService = feeService;
  }

  @PostMapping("/collect")
  @ResponseStatus(HttpStatus.CREATED)
  public ReceiptResponse collect(@Valid @RequestBody CollectFeeRequest req) {
    return feeService.collectFee(req);
  }
}
