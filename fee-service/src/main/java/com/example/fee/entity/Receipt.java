package com.example.fee.entity;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Entity
@Table(name = "receipts",
    indexes = {
        @Index(name = "idx_receipt_student", columnList = "studentId"),
        @Index(name = "idx_receipt_reference", columnList = "referenceNumber")
    }
)
public class Receipt {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false, length = 32)
  private String studentId;

  @Column(nullable = false, length = 120)
  private String studentName;

  @Column(nullable = false, length = 20)
  private String grade;

  @Column(nullable = false, length = 120)
  private String schoolName;

  @Column(nullable = false)
  private OffsetDateTime transactionDateTime;

  @Column(nullable = false, length = 64, unique = true)
  private String referenceNumber;

  @Column(nullable = false, length = 20)
  private String paymentMethod;

  @Column(nullable = false, precision = 12, scale = 2)
  private BigDecimal feeAmount;

  @Column(nullable = false, length = 3)
  private String currency;

  public Receipt() {}

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }

  public String getStudentId() { return studentId; }
  public void setStudentId(String studentId) { this.studentId = studentId; }

  public String getStudentName() { return studentName; }
  public void setStudentName(String studentName) { this.studentName = studentName; }

  public String getGrade() { return grade; }
  public void setGrade(String grade) { this.grade = grade; }

  public String getSchoolName() { return schoolName; }
  public void setSchoolName(String schoolName) { this.schoolName = schoolName; }

  public OffsetDateTime getTransactionDateTime() { return transactionDateTime; }
  public void setTransactionDateTime(OffsetDateTime transactionDateTime) { this.transactionDateTime = transactionDateTime; }

  public String getReferenceNumber() { return referenceNumber; }
  public void setReferenceNumber(String referenceNumber) { this.referenceNumber = referenceNumber; }

  public String getPaymentMethod() { return paymentMethod; }
  public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }

  public BigDecimal getFeeAmount() { return feeAmount; }
  public void setFeeAmount(BigDecimal feeAmount) { this.feeAmount = feeAmount; }

  public String getCurrency() { return currency; }
  public void setCurrency(String currency) { this.currency = currency; }
}
