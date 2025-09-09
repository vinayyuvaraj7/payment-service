package com.ecommerce.paymentservice.services;

import org.springframework.stereotype.Service;

@Service
public class RazorPayPaymentGateway implements PaymentGateway {
    @Override
    public String generatePaymentLink() {
        // Logic to generate RazorPay payment link
        return null;
    }
}
