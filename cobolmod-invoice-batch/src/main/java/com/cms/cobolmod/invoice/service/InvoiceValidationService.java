package com.cms.cobolmod.invoice.service;

import com.cms.cobolmod.common.DateUtils;
import com.cms.cobolmod.invoice.domain.InvoiceConstants;
import com.cms.cobolmod.invoice.domain.InvoiceRecord;
import org.springframework.stereotype.Service;

import java.util.regex.Pattern;

@Service
public class InvoiceValidationService {
    private static final Pattern ALPHANUMERIC_HYPHEN_PATTERN = 
        Pattern.compile("^[A-Za-z0-9-]+$");
    
    public String validate(InvoiceRecord record) {
        if (!isValidInvoiceNumber(record.getInvoiceNumber())) {
            return "ERROR: Invoice number has special characters";
        }
        
        if (!DateUtils.isValidYyyyMmDdFormat(record.getInvoiceDate())) {
            return "ERROR: Invalid invoice date format";
        }
        
        if (!DateUtils.isValidYyyyMmDdFormat(record.getPaymentDate())) {
            return "ERROR: Invalid payment date format";
        }
        
        if (record.getPaymentAmount().isGreaterThan(InvoiceConstants.MAX_PAYMENT_AMOUNT)) {
            return "ERROR: Payment amount exceeds max 999999999.99";
        }
        
        if (DateUtils.compareAsNumeric(record.getPaymentDate(), record.getInvoiceDate()) > 0) {
            return "ERROR: Payment date is greater than invoice date";
        }
        
        return null;
    }
    
    private boolean isValidInvoiceNumber(String invoiceNumber) {
        if (invoiceNumber == null || invoiceNumber.trim().isEmpty()) {
            return false;
        }
        
        return ALPHANUMERIC_HYPHEN_PATTERN.matcher(invoiceNumber).matches();
    }
}
