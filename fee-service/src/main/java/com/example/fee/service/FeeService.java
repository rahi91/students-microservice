package com.example.fee.service;

import com.example.fee.client.StudentClient;
import com.example.fee.dto.CollectFeeRequest;
import com.example.fee.dto.ReceiptResponse;
import com.example.fee.dto.StudentDto;
import com.example.fee.entity.Receipt;
import com.example.fee.exception.NotFoundException;
import com.example.fee.repository.ReceiptRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class FeeService {

  private final ReceiptRepository receiptRepository;
  private final StudentClient studentClient;

  public FeeService(ReceiptRepository receiptRepository, StudentClient studentClient) {
    this.receiptRepository = receiptRepository;
    this.studentClient = studentClient;
  }

  @Transactional
  public ReceiptResponse collectFee(CollectFeeRequest req) {
    StudentDto student = studentClient.getStudentOrThrow(req.getStudentId());

    Receipt receipt = new Receipt();
    receipt.setStudentId(student.getStudentId());
    receipt.setStudentName(student.getStudentName());
    receipt.setGrade(student.getGrade());
    receipt.setSchoolName(student.getSchoolName());
    receipt.setTransactionDateTime(OffsetDateTime.now());
    receipt.setReferenceNumber(generateReference());
    receipt.setPaymentMethod(req.getPaymentMethod());
    receipt.setFeeAmount(req.getAmount());
    receipt.setCurrency(req.getCurrency());

    Receipt saved = receiptRepository.save(receipt);
    return toResponse(saved);
  }

  @Transactional(readOnly = true)
  public ReceiptResponse getByReference(String referenceNumber) {
    Receipt r = receiptRepository.findByReferenceNumber(referenceNumber)
        .orElseThrow(() -> new NotFoundException("Receipt not found: " + referenceNumber));
    return toResponse(r);
  }

  @Transactional(readOnly = true)
  public List<ReceiptResponse> getByStudent(String studentId) {
    List<Receipt> receipts = receiptRepository.findByStudentIdOrderByTransactionDateTimeDesc(studentId);
    List<ReceiptResponse> out = new ArrayList<ReceiptResponse>();
    for (Receipt r : receipts) { out.add(toResponse(r)); }
    return out;
  }

  private String generateReference() {
    return "REF-" + UUID.randomUUID().toString().replace("-", "").substring(0, 12).toUpperCase();
  }

  private ReceiptResponse toResponse(Receipt r) {
    ReceiptResponse resp = new ReceiptResponse();
    resp.setId(r.getId());
    resp.setTransactionDateTime(r.getTransactionDateTime());
    resp.setStudentId(r.getStudentId());
    resp.setStudentName(r.getStudentName());
    resp.setGrade(r.getGrade());
    resp.setSchoolName(r.getSchoolName());
    resp.setReferenceNumber(r.getReferenceNumber());
    resp.setPaymentMethod(r.getPaymentMethod());
    resp.setFeeAmount(r.getFeeAmount());
    resp.setCurrency(r.getCurrency());
    return resp;
  }
}
