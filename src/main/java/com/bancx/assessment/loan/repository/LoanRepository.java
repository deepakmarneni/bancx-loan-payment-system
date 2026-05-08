package com.bancx.assessment.loan.repository;

import com.bancx.assessment.loan.entity.Loan;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoanRepository extends JpaRepository<Loan, String> {
}
