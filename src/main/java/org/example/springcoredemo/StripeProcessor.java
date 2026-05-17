package org.example.springcoredemo;

import org.springframework.stereotype.Component;

@Component
public class StripeProcessor implements PaymentProcessor{

    @Override
    public void pay(double amount) {
        System.out.println("Stripe processed payment of $" + amount);;
    }
}
