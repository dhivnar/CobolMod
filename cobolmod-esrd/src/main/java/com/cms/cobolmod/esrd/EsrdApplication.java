package com.cms.cobolmod.esrd;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {"com.cms.cobolmod.common", "com.cms.cobolmod.esrd"})
public class EsrdApplication {
    public static void main(String[] args) {
        SpringApplication.run(EsrdApplication.class, args);
    }
}
