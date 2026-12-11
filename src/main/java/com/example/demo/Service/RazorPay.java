package com.example.demo.Service;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
/*
@Primary
*/
@Qualifier("razorpay")
public class RazorPay implements PaymentGateway{
    @Override
    public String pay() {
        return "Paying Via RazorPay Gateway";
    }
}
