package com.invoice.processor;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class InvoiceProcessorApplication {
    
    public static void main(String[] args) {
        System.exit(SpringApplication.exit(SpringApplication.run(InvoiceProcessorApplication.class, args)));
    }
}
