package com.bancx.assessment.payment.controller;

import com.bancx.assessment.payment.dto.PaymentResponse;
import com.bancx.assessment.payment.dto.RecordPaymentRequest;
import com.bancx.assessment.payment.services.PaymentService;
import javax.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PaymentResponse recordPayment(@Valid @RequestBody RecordPaymentRequest request) {
        return paymentService.recordPayment(request);
    }
}
