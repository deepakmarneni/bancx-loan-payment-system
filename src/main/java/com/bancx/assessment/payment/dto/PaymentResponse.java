package com.bancx.assessment.payment.dto;

import java.math.BigDecimal;
import java.time.Instant;

public class PaymentResponse {
    private String paymentId;
    private String loanId;
    private BigDecimal paymentAmount;
    private Instant createdAt;
    private BigDecimal loanRemainingBalance;

    public String getPaymentId() { return paymentId; }
    public void setPaymentId(String paymentId) { this.paymentId = paymentId; }
    public String getLoanId() { return loanId; }
    public void setLoanId(String loanId) { this.loanId = loanId; }
    public BigDecimal getPaymentAmount() { return paymentAmount; }
    public void setPaymentAmount(BigDecimal paymentAmount) { this.paymentAmount = paymentAmount; }
    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
    public BigDecimal getLoanRemainingBalance() { return loanRemainingBalance; }
    public void setLoanRemainingBalance(BigDecimal loanRemainingBalance) { this.loanRemainingBalance = loanRemainingBalance; }
}
