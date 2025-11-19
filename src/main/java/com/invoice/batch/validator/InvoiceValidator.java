package com.invoice.batch.validator;

import com.invoice.batch.model.InvoiceRecord;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.regex.Pattern;

@Component
public class InvoiceValidator {
    
    private static final BigDecimal MAX_PAYMENT_AMOUNT = new BigDecimal("999999999.99");
    private static final Pattern DATE_PATTERN = Pattern.compile("^\\d{4}-\\d{2}-\\d{2}$");
    private static final Pattern INVOICE_NUMBER_PATTERN = Pattern.compile("^[A-Za-z0-9-]+$");
    
    public String validate(InvoiceRecord record) {
        String error = validateInvoiceNumber(record.getInvoiceNumber());
        if (error != null) {
            return error;
        }
        
        error = validateDateFormat(record.getInvoiceDate(), "invoice");
        if (error != null) {
            return error;
        }
        
        error = validateDateFormat(record.getPaymentDate(), "payment");
        if (error != null) {
            return error;
        }
        
        error = validatePaymentAmount(record.getPaymentAmount());
        if (error != null) {
            return error;
        }
        
        error = validatePaymentDateLogic(record.getInvoiceDate(), record.getPaymentDate());
        if (error != null) {
            return error;
        }
        
        return null;
    }
    
    private String validateInvoiceNumber(String invoiceNumber) {
        if (invoiceNumber == null || invoiceNumber.trim().isEmpty()) {
            return "ERROR: Invoice number is empty";
        }
        
        if (!INVOICE_NUMBER_PATTERN.matcher(invoiceNumber).matches()) {
            return "ERROR: Invoice number has special characters";
        }
        
        return null;
    }
    
    private String validateDateFormat(String date, String fieldName) {
        if (date == null || date.length() != 10) {
            return String.format("ERROR: Invalid %s date format", fieldName);
        }
        
        if (!DATE_PATTERN.matcher(date).matches()) {
            return String.format("ERROR: Invalid %s date format", fieldName);
        }
        
        if (date.charAt(4) != '-' || date.charAt(7) != '-') {
            return String.format("ERROR: Invalid %s date format", fieldName);
        }
        
        try {
            int year = Integer.parseInt(date.substring(0, 4));
            int month = Integer.parseInt(date.substring(5, 7));
            int day = Integer.parseInt(date.substring(8, 10));
            
            if (year == 0 || month == 0 || day == 0) {
                return String.format("ERROR: Invalid %s date format", fieldName);
            }
        } catch (NumberFormatException e) {
            return String.format("ERROR: Invalid %s date format", fieldName);
        }
        
        return null;
    }
    
    private String validatePaymentAmount(BigDecimal paymentAmount) {
        if (paymentAmount == null) {
            return "ERROR: Payment amount is null";
        }
        
        if (paymentAmount.compareTo(MAX_PAYMENT_AMOUNT) > 0) {
            return "ERROR: Payment amount exceeds max 999999999.99";
        }
        
        return null;
    }
    
    private String validatePaymentDateLogic(String invoiceDate, String paymentDate) {
        if (invoiceDate == null || paymentDate == null) {
            return "ERROR: Date is null";
        }
        
        String invoiceDateNumeric = invoiceDate.replace("-", "");
        String paymentDateNumeric = paymentDate.replace("-", "");
        
        try {
            long invoiceDateNum = Long.parseLong(invoiceDateNumeric);
            long paymentDateNum = Long.parseLong(paymentDateNumeric);
            
            if (paymentDateNum > invoiceDateNum) {
                return "ERROR: Payment date is greater than invoice date";
            }
        } catch (NumberFormatException e) {
            return "ERROR: Invalid date format for comparison";
        }
        
        return null;
    }
}
