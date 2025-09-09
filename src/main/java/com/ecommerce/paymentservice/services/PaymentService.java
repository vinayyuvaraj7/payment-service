package com.ecommerce.paymentservice.services;

import org.springframework.stereotype.Service;

@Service
public class PaymentService {
    private PaymentGatewaySelector selector;

    public PaymentService(PaymentGatewaySelector selector) {
        this.selector = selector;
    }


    public String generatePaymentLink() {
        // Logic to update the DB before the payment starts

        return selector.getPaymentGateway().generatePaymentLink();
    }

}
