package com.cms.cobolmod.invoice.service;

import com.cms.cobolmod.common.Money;
import com.cms.cobolmod.invoice.domain.TaxResult;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class TaxCalculationService {
    private static final Logger logger = LoggerFactory.getLogger(TaxCalculationService.class);
    private static final BigDecimal VAT_RATE = new BigDecimal("0.20");
    
    public TaxResult calculateTax(String customerNumber, String invoiceNumber, Money paymentAmount) {
        try {
            Money vatAmount = paymentAmount.multiply(VAT_RATE);
            logger.debug("Calculated VAT for customer {} invoice {}: {}", 
                customerNumber, invoiceNumber, vatAmount);
            return TaxResult.success(vatAmount);
        } catch (Exception e) {
            logger.error("Tax calculation failed for customer {} invoice {}", 
                customerNumber, invoiceNumber, e);
            return TaxResult.failure();
        }
    }
}
