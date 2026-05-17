package org.example.springcoredemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringCoreDemoApplication {

    public static void main(String[] args) {

        ApplicationContext context = SpringApplication.run(SpringCoreDemoApplication.class, args);


        PaymentService paymentService = context.getBean(PaymentService.class);
        paymentService.pay(100000.00);
    }


}
