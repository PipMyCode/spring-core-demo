package org.example.springcoredemo;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class PayStackProcessor implements PaymentProcessor{

    @Override
    public void pay(double amount) {
        System.out.println("PayStack processed payment of ₦" + amount);
    }
}
