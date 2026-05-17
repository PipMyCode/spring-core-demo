package org.example.springcoredemo;

import org.springframework.stereotype.Component;

@Component
public class PaypalProcessor implements PaymentProcessor{

    @Override
    public void pay(double amount) {
        System.out.println("Paypal processed payment of $" + amount);
    }
}
