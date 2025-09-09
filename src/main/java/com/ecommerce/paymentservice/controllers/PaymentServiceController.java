package com.ecommerce.paymentservice.controllers;

import com.ecommerce.paymentservice.services.PaymentGateway;
import com.ecommerce.paymentservice.services.PaymentService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PaymentServiceController {

    private PaymentService paymentService;

    public PaymentServiceController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/payment")
    public String intiatePayment() {
        // Implementation for initiating payment
        return paymentService.generatePaymentLink();
    }
}
