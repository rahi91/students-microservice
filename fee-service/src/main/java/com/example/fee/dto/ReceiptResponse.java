package com.example.fee.dto;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

public class ReceiptResponse {
  private Long id;
  private OffsetDateTime transactionDateTime;
  private String studentId;
  private String studentName;
  private String grade;
  private String schoolName;
  private String referenceNumber;
  private String paymentMethod;
  private BigDecimal feeAmount;
  private String currency;

  public ReceiptResponse() {}

  public ReceiptResponse(Long id, OffsetDateTime transactionDateTime, String studentId, String studentName,
                         String grade, String schoolName, String referenceNumber, String paymentMethod,
                         BigDecimal feeAmount, String currency) {
    this.id = id;
    this.transactionDateTime = transactionDateTime;
    this.studentId = studentId;
    this.studentName = studentName;
    this.grade = grade;
    this.schoolName = schoolName;
    this.referenceNumber = referenceNumber;
    this.paymentMethod = paymentMethod;
    this.feeAmount = feeAmount;
    this.currency = currency;
  }

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }

  public OffsetDateTime getTransactionDateTime() { return transactionDateTime; }
  public void setTransactionDateTime(OffsetDateTime transactionDateTime) { this.transactionDateTime = transactionDateTime; }

  public String getStudentId() { return studentId; }
  public void setStudentId(String studentId) { this.studentId = studentId; }

  public String getStudentName() { return studentName; }
  public void setStudentName(String studentName) { this.studentName = studentName; }

  public String getGrade() { return grade; }
  public void setGrade(String grade) { this.grade = grade; }

  public String getSchoolName() { return schoolName; }
  public void setSchoolName(String schoolName) { this.schoolName = schoolName; }

  public String getReferenceNumber() { return referenceNumber; }
  public void setReferenceNumber(String referenceNumber) { this.referenceNumber = referenceNumber; }

  public String getPaymentMethod() { return paymentMethod; }
  public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }

  public BigDecimal getFeeAmount() { return feeAmount; }
  public void setFeeAmount(BigDecimal feeAmount) { this.feeAmount = feeAmount; }

  public String getCurrency() { return currency; }
  public void setCurrency(String currency) { this.currency = currency; }
}
