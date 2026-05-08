package com.bancx.assessment.loan.controller;

import com.bancx.assessment.loan.dto.CreateLoanRequest;
import com.bancx.assessment.loan.dto.LoanResponse;
import com.bancx.assessment.loan.services.LoanService;
import javax.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/loans")
public class LoanController {

    private final LoanService loanService;

    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LoanResponse createLoan(@Valid @RequestBody CreateLoanRequest request) {
        return LoanResponse.from(loanService.createLoan(request));
    }

    @GetMapping("/{loanId}")
    public LoanResponse getLoan(@PathVariable String loanId) {
        return LoanResponse.from(loanService.getLoan(loanId));
    }
}
