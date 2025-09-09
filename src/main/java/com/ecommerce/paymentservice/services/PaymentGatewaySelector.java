package com.ecommerce.paymentservice.services;

import org.springframework.stereotype.Service;

@Service
public class PaymentGatewaySelector {

    private RazorPayPaymentGateway razorPayPaymentGateway;
    private StripePaymentGateway stripePaymentGateway;

    public PaymentGatewaySelector(RazorPayPaymentGateway razorPayPaymentGateway,
                                  StripePaymentGateway stripePaymentGateway) {
        this.razorPayPaymentGateway = razorPayPaymentGateway;
        this.stripePaymentGateway = stripePaymentGateway;
    }

    public PaymentGateway getPaymentGateway() {
        // Logic to select and return the appropriate payment gateway
        // For example, based on configuration or user preference

        return stripePaymentGateway; // Example: returning StripePaymentService
    }
}
