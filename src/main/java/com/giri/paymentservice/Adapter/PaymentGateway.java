package com.giri.paymentservice.Adapter;

import org.springframework.stereotype.Component;

import com.giri.paymentservice.models.Payment;
import com.stripe.exception.StripeException;

public interface PaymentGateway {

	Payment createPaymentLink(long l)  throws StripeException;
}
