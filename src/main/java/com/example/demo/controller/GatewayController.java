package com.example.demo.controller;

import com.example.demo.Service.PaymentGateway;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class GatewayController
{
    //Field Injection
//    @Autowired
//    PaymentGateway paymentGateway;

    private final PaymentGateway paymentGateway;

    //Constructor DI (For making Injected field immutable so once initiate cant be changed again)

    public GatewayController(@Qualifier("paytmpay") PaymentGateway paymentGateway) {
        this.paymentGateway = paymentGateway;
    }

    @GetMapping("/pay")
    public String paymentPaying(){
        String message = paymentGateway.pay();
        return message;
    }
}
