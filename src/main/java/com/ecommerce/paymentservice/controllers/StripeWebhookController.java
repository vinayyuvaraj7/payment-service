package com.ecommerce.paymentservice.controllers;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StripeWebhookController {

    @PostMapping("/webhook")
    public void webhookHandler(@RequestBody Object payload) {
        // Implementation for handling Stripe webhooks
        System.out.println(payload);
    }
}
