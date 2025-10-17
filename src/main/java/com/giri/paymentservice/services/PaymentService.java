package com.giri.paymentservice.services;

import com.giri.paymentservice.Adapter.PaymentGateway;
import com.giri.paymentservice.models.Payment;
import com.stripe.exception.StripeException;

public interface PaymentService {

	Payment createPaymentLink(long l) throws StripeException;




}
