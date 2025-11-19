package com.invoice.processor.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@Slf4j
public class TaxCalculationService {
    
    public BigDecimal calculateVAT(String customerNumber, String invoiceNumber) {
        log.debug("Calculating VAT for customer: {}, invoice: {}", customerNumber, invoiceNumber);
        
        BigDecimal vatAmount = BigDecimal.ZERO;
        
        return vatAmount;
    }
}
