package com.bancx.assessment.payment.services;

import com.bancx.assessment.loan.entity.Loan;
import com.bancx.assessment.loan.entity.LoanStatus;
import com.bancx.assessment.loan.services.LoanService;
import com.bancx.assessment.payment.dto.PaymentResponse;
import com.bancx.assessment.payment.dto.RecordPaymentRequest;
import com.bancx.assessment.payment.entity.Payment;
import com.bancx.assessment.payment.repository.PaymentRepository;
import com.bancx.assessment.shared.InvalidLoanStateException;
import com.bancx.assessment.shared.OverpaymentException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final LoanService loanService;

    public PaymentService(PaymentRepository paymentRepository, LoanService loanService) {
        this.paymentRepository = paymentRepository;
        this.loanService = loanService;
    }

    @Transactional
    public PaymentResponse recordPayment(RecordPaymentRequest request) {
        Loan loan = loanService.getLoan(request.getLoanId());

        if (loan.getStatus() == LoanStatus.SETTLED) {
            throw new InvalidLoanStateException("Loan is already settled");
        }

        BigDecimal newBalance = loan.getRemainingBalance().subtract(request.getPaymentAmount());
        if (newBalance.compareTo(BigDecimal.ZERO) < 0) {
            throw new OverpaymentException("Payment exceeds remaining loan balance");
        }

        loan.setRemainingBalance(newBalance);
        if (newBalance.compareTo(BigDecimal.ZERO) == 0) {
            loan.setStatus(LoanStatus.SETTLED);
        }
        loanService.save(loan);

        Payment payment = new Payment(UUID.randomUUID().toString(), request.getLoanId(), request.getPaymentAmount(), Instant.now());
        paymentRepository.save(payment);

        PaymentResponse response = new PaymentResponse();
        response.setPaymentId(payment.getPaymentId());
        response.setLoanId(payment.getLoanId());
        response.setPaymentAmount(payment.getPaymentAmount());
        response.setCreatedAt(payment.getCreatedAt());
        response.setLoanRemainingBalance(loan.getRemainingBalance());
        return response;
    }
}
