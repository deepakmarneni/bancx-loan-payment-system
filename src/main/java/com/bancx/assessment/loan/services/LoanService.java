package com.bancx.assessment.loan.services;

import com.bancx.assessment.loan.dto.CreateLoanRequest;
import com.bancx.assessment.loan.entity.Loan;
import com.bancx.assessment.loan.entity.LoanStatus;
import com.bancx.assessment.loan.repository.LoanRepository;
import com.bancx.assessment.shared.LoanNotFoundException;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class LoanService {

    private final LoanRepository loanRepository;

    public LoanService(LoanRepository loanRepository) {
        this.loanRepository = loanRepository;
    }

    public Loan createLoan(CreateLoanRequest request) {
        Loan loan = new Loan(
                UUID.randomUUID().toString(),
                request.getLoanAmount(),
                request.getLoanAmount(),
                request.getTerm(),
                LoanStatus.ACTIVE
        );
        return loanRepository.save(loan);
    }

    public Loan getLoan(String loanId) {
        return loanRepository.findById(loanId)
                .orElseThrow(() -> new LoanNotFoundException(loanId));
    }

    public Loan save(Loan loan) {
        return loanRepository.save(loan);
    }
}
