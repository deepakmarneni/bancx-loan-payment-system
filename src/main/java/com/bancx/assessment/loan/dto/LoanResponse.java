package com.bancx.assessment.loan.dto;

import com.bancx.assessment.loan.entity.Loan;
import com.bancx.assessment.loan.entity.LoanStatus;
import java.math.BigDecimal;

public class LoanResponse {
    private String loanId;
    private BigDecimal loanAmount;
    private BigDecimal remainingBalance;
    private Integer term;
    private LoanStatus status;

    public static LoanResponse from(Loan loan) {
        LoanResponse response = new LoanResponse();
        response.setLoanId(loan.getLoanId());
        response.setLoanAmount(loan.getLoanAmount());
        response.setRemainingBalance(loan.getRemainingBalance());
        response.setTerm(loan.getTerm());
        response.setStatus(loan.getStatus());
        return response;
    }

    public String getLoanId() { return loanId; }
    public void setLoanId(String loanId) { this.loanId = loanId; }
    public BigDecimal getLoanAmount() { return loanAmount; }
    public void setLoanAmount(BigDecimal loanAmount) { this.loanAmount = loanAmount; }
    public BigDecimal getRemainingBalance() { return remainingBalance; }
    public void setRemainingBalance(BigDecimal remainingBalance) { this.remainingBalance = remainingBalance; }
    public Integer getTerm() { return term; }
    public void setTerm(Integer term) { this.term = term; }
    public LoanStatus getStatus() { return status; }
    public void setStatus(LoanStatus status) { this.status = status; }
}
