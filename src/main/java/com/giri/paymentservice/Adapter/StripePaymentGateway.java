package com.giri.paymentservice.Adapter;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.giri.paymentservice.models.Payment;
import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.PaymentLink;
import com.stripe.model.Price;
import com.stripe.model.Product;
import com.stripe.param.PaymentLinkCreateParams;
import com.stripe.param.PriceCreateParams;
import com.stripe.param.ProductCreateParams;

@Service
public class StripePaymentGateway implements PaymentGateway{

    @Value("${stripe.key}")
    private String stripeKey;
    private PaymentGateway paymentGateway;

// Set your secret key. Remember to switch to your live secret key in production.
// See your keys here: https://dashboard.stripe.com/apikeys

    public Payment createPaymentLink(long productId) throws StripeException {
        Stripe.apiKey = stripeKey;

        ProductCreateParams productCreateParams =
          ProductCreateParams.builder().setName("Gold Plan").build();

        Product product = Product.create(productCreateParams);

        PriceCreateParams priceCreateParams =
                PriceCreateParams.builder()
                        .setCurrency("usd")
                        .setUnitAmount(1000L)
                        .setProduct(String.valueOf(product.getId()))
                        .build();

        Price price = Price.create(priceCreateParams);
        
     // Set your secret key. Remember to switch to your live secret key in production.
     // See your keys here: https://dashboard.stripe.com/apikeys
     PaymentLinkCreateParams createParams =
       PaymentLinkCreateParams.builder()
         .addLineItem(
           PaymentLinkCreateParams.LineItem.builder()
             .setPrice(String.valueOf(price.getId()))
             .setQuantity(1L)
             .build()
         )
         .build();

     PaymentLink paymentLink = PaymentLink.create(createParams);
     System.out.println(paymentLink);
     
     Payment payment= new Payment();
     payment.setLink(paymentLink.getUrl());
     
     return payment;
    }
}










