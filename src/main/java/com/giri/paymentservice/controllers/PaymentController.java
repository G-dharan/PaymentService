package com.giri.paymentservice.controllers;


import com.giri.paymentservice.models.Payment;
import com.giri.paymentservice.services.PaymentService;
import com.stripe.exception.StripeException;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    private PaymentService paymentService;


    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }


    @GetMapping("/getPaymentLink")
    public Payment getPaymentPaymentLink() throws StripeException {
        return paymentService.createPaymentLink(5l);
    }
}
