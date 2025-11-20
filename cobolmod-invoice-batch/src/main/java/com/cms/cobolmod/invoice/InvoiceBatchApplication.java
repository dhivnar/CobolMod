package com.cms.cobolmod.invoice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {"com.cms.cobolmod.common", "com.cms.cobolmod.invoice"})
public class InvoiceBatchApplication {
    public static void main(String[] args) {
        System.exit(SpringApplication.exit(SpringApplication.run(InvoiceBatchApplication.class, args)));
    }
}
