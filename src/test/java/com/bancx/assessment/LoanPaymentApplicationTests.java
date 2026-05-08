package com.bancx.assessment;

import com.bancx.assessment.loan.dto.CreateLoanRequest;
import com.bancx.assessment.loan.repository.LoanRepository;
import com.bancx.assessment.payment.dto.PaymentResponse;
import com.bancx.assessment.payment.dto.RecordPaymentRequest;
import com.bancx.assessment.loan.entity.Loan;
import com.bancx.assessment.loan.entity.LoanStatus;
import com.bancx.assessment.loan.services.LoanService;
import com.bancx.assessment.payment.services.PaymentService;
import com.bancx.assessment.shared.OverpaymentException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@SpringBootTest
@Transactional
class LoanPaymentApplicationTests {

    @Autowired
    private LoanService loanService;

    @Autowired
    private PaymentService paymentService;

    @Autowired
    private LoanRepository loanRepository;

    @Test
    void createLoanSuccessfully() {
        CreateLoanRequest request = new CreateLoanRequest();
        request.setLoanAmount(new BigDecimal("1000.00"));
        request.setTerm(12);

        Loan loan = loanService.createLoan(request);

        assertThat(loan.getLoanId()).isNotNull();
        assertThat(loan.getLoanAmount()).isEqualByComparingTo("1000.00");
        assertThat(loan.getRemainingBalance()).isEqualByComparingTo("1000.00");
        assertThat(loan.getStatus()).isEqualTo(LoanStatus.ACTIVE);
        assertThat(loanRepository.count()).isEqualTo(1);
    }

    @Test
    void paymentReducesLoanBalance() {
        CreateLoanRequest request = new CreateLoanRequest();
        request.setLoanAmount(new BigDecimal("500.00"));
        request.setTerm(6);
        Loan loan = loanService.createLoan(request);

        RecordPaymentRequest paymentRequest = new RecordPaymentRequest();
        paymentRequest.setLoanId(loan.getLoanId());
        paymentRequest.setPaymentAmount(new BigDecimal("100.00"));

        PaymentResponse response = paymentService.recordPayment(paymentRequest);
        Loan updatedLoan = loanService.getLoan(loan.getLoanId());

        assertThat(response.getLoanRemainingBalance()).isEqualByComparingTo("400.00");
        assertThat(updatedLoan.getRemainingBalance()).isEqualByComparingTo("400.00");
        assertThat(updatedLoan.getStatus()).isEqualTo(LoanStatus.ACTIVE);
    }

    @Test
    void overpaymentRaisesError() {
        CreateLoanRequest request = new CreateLoanRequest();
        request.setLoanAmount(new BigDecimal("300.00"));
        request.setTerm(4);
        Loan loan = loanService.createLoan(request);

        RecordPaymentRequest paymentRequest = new RecordPaymentRequest();
        paymentRequest.setLoanId(loan.getLoanId());
        paymentRequest.setPaymentAmount(new BigDecimal("350.00"));

        assertThatThrownBy(() -> paymentService.recordPayment(paymentRequest))
                .isInstanceOf(OverpaymentException.class)
                .hasMessageContaining("Payment exceeds remaining loan balance");
    }

    @Test
    void fullPaymentSettlesLoan() {
        CreateLoanRequest request = new CreateLoanRequest();
        request.setLoanAmount(new BigDecimal("250.00"));
        request.setTerm(3);
        Loan loan = loanService.createLoan(request);

        RecordPaymentRequest paymentRequest = new RecordPaymentRequest();
        paymentRequest.setLoanId(loan.getLoanId());
        paymentRequest.setPaymentAmount(new BigDecimal("250.00"));

        paymentService.recordPayment(paymentRequest);
        Loan updatedLoan = loanService.getLoan(loan.getLoanId());

        assertThat(updatedLoan.getRemainingBalance()).isEqualByComparingTo("0.00");
        assertThat(updatedLoan.getStatus()).isEqualTo(LoanStatus.SETTLED);
    }
}
