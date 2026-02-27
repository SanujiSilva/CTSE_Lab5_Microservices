package com.example.payment;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

//Main application class for the Payment Service, annotated with @SpringBootApplication to enable auto-configuration and component scanning. It contains the main method to run the Spring Boot application.

@SpringBootApplication
public class PaymentServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(PaymentServiceApplication.class, args);
    }
}
