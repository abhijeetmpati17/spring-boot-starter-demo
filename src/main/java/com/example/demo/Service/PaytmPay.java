package com.example.demo.Service;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Qualifier("paytmpay")
public class PaytmPay implements PaymentGateway
{

    @Override
    public String pay() {
        return "Paying Via PaytmPay Gateway";
    }
}
