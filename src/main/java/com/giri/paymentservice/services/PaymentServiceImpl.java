package com.giri.paymentservice.services;

import org.springframework.stereotype.Service;

import com.giri.paymentservice.Adapter.PaymentGateway;
import com.giri.paymentservice.Adapter.StripePaymentGateway;
import com.giri.paymentservice.models.Payment;
import com.stripe.exception.StripeException;

@Service
public class PaymentServiceImpl implements PaymentService {
	
	
	private PaymentGateway gateway;
	
	

	public PaymentServiceImpl(StripePaymentGateway gateway) {
		super();
		this.gateway = gateway;
	}



	@Override
	public Payment createPaymentLink(long l) throws StripeException {
		// TODO Auto-generated method stub
		return gateway.createPaymentLink(l);
	}

}
