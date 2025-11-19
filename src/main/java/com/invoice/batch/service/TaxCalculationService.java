package com.invoice.batch.service;

import com.invoice.batch.model.InvoiceRecord;
import com.invoice.batch.model.TaxRecord;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
@Slf4j
public class TaxCalculationService {
    
    private static final BigDecimal VAT_RATE = new BigDecimal("0.20");
    
    public TaxRecord calculateTax(InvoiceRecord record) {
        try {
            BigDecimal vatAmount = record.getPaymentAmount()
                    .multiply(VAT_RATE)
                    .setScale(2, RoundingMode.HALF_UP);
            
            TaxRecord taxRecord = new TaxRecord();
            taxRecord.setCustomerNumber(record.getCustomerNumber());
            taxRecord.setInvoiceNumber(record.getInvoiceNumber());
            taxRecord.setInvoiceAmount(record.getInvoiceAmount());
            taxRecord.setInvoiceDueAmount(record.getInvoiceDueAmount());
            taxRecord.setInvoiceDate(record.getInvoiceDate());
            taxRecord.setPaymentAmount(record.getPaymentAmount());
            taxRecord.setPaymentDate(record.getPaymentDate());
            taxRecord.setVatAmount(vatAmount);
            
            log.debug("Calculated VAT {} for customer {} invoice {}", 
                    vatAmount, record.getCustomerNumber(), record.getInvoiceNumber());
            
            return taxRecord;
        } catch (Exception e) {
            log.error("Error calculating tax for customer {} invoice {}", 
                    record.getCustomerNumber(), record.getInvoiceNumber(), e);
            throw new RuntimeException("Tax calculation failed", e);
        }
    }
}
