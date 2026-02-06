package com.example.fee.dto;

import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import java.math.BigDecimal;

public class CollectFeeRequest {

  @NotBlank
  private String studentId;

  @NotNull
  @DecimalMin(value = "0.01")
  private BigDecimal amount;

  @NotBlank
  @Pattern(regexp = "^(CASH|CARD|ONLINE)$", message = "paymentMethod must be CASH/CARD/ONLINE")
  private String paymentMethod;

  @NotBlank
  @Pattern(regexp = "^[A-Z]{3}$", message = "currency must be like AED/USD/INR")
  private String currency;

  public String getStudentId() { return studentId; }
  public void setStudentId(String studentId) { this.studentId = studentId; }

  public BigDecimal getAmount() { return amount; }
  public void setAmount(BigDecimal amount) { this.amount = amount; }

  public String getPaymentMethod() { return paymentMethod; }
  public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }

  public String getCurrency() { return currency; }
  public void setCurrency(String currency) { this.currency = currency; }
}
