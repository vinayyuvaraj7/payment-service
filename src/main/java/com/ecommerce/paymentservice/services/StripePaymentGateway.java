package com.ecommerce.paymentservice.services;

import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.PaymentLink;
import com.stripe.model.Price;
import com.stripe.param.PaymentLinkCreateParams;
import com.stripe.param.PriceCreateParams;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class StripePaymentGateway implements PaymentGateway {

    @Value("${stripe.api.key}")
    private String stripeApiKey;

    @Override
    public String generatePaymentLink() {
        // Logic to generate Stripe payment link
        // Make sure to set your Stripe API key from the Stripe dashboard
        Stripe.apiKey = stripeApiKey;

        Price price = getPrice();

        try {
            PaymentLinkCreateParams params =
                    PaymentLinkCreateParams.builder()
                            .addLineItem(
                                    PaymentLinkCreateParams.LineItem.builder()
                                            .setPrice(price.getId())
                                            .setQuantity(1L)
                                            .build()
                            ).setAfterCompletion(PaymentLinkCreateParams.AfterCompletion
                                    .builder()
                                    .setType(PaymentLinkCreateParams.AfterCompletion.Type.REDIRECT)
                                    .setRedirect(PaymentLinkCreateParams.AfterCompletion.Redirect.builder()
                                            .setUrl("https://www.google.com").build()).build())
                            .build();

            PaymentLink paymentLink = PaymentLink.create(params);
            return paymentLink.getUrl();
        } catch (StripeException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    private Price getPrice() {

        try {
            PriceCreateParams params = PriceCreateParams.builder()
                    .setCurrency("inr")
                    .setUnitAmount(5000L) // Amount in the smallest currency unit (e.g., cents for USD)
                    .setProductData(
                            PriceCreateParams.ProductData.builder()
                                    .setName("Macbook Air")
                                    .build()
                    )
                    .build();


            return Price.create(params);
        } catch (StripeException e) {
            throw new RuntimeException(e.getMessage());
        }
    }
}
