package com.invoice.processor.service;

import com.invoice.processor.model.InvoiceRecord;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.regex.Pattern;

@Service
@Slf4j
public class ValidationService {
    
    private static final BigDecimal MAX_PAYMENT_AMOUNT = new BigDecimal("999999999.99");
    private static final Pattern INVOICE_NUMBER_PATTERN = Pattern.compile("^[A-Za-z0-9-]+$");
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    
    public String validateRecord(InvoiceRecord record) {
        if (!validateInvoiceNumber(record.getInvoiceNumber())) {
            return "ERROR: Invoice number has special characters";
        }
        
        String invoiceDateError = validateDateFormat(record.getInvoiceDate());
        if (invoiceDateError != null) {
            return "ERROR: Invalid invoice date format";
        }
        
        String paymentDateError = validateDateFormat(record.getPaymentDate());
        if (paymentDateError != null) {
            return "ERROR: Invalid payment date format";
        }
        
        if (record.getPaymentAmount().compareTo(MAX_PAYMENT_AMOUNT) > 0) {
            return "ERROR: Payment amount exceeds max 999999999.99";
        }
        
        if (record.getPaymentDate().isAfter(record.getInvoiceDate())) {
            return "ERROR: Payment date is greater than invoice date";
        }
        
        return null;
    }
    
    private boolean validateInvoiceNumber(String invoiceNumber) {
        if (invoiceNumber == null || invoiceNumber.trim().isEmpty()) {
            return false;
        }
        return INVOICE_NUMBER_PATTERN.matcher(invoiceNumber).matches();
    }
    
    private String validateDateFormat(LocalDate date) {
        if (date == null) {
            return "Date is null";
        }
        return null;
    }
    
    public LocalDate parseDate(String dateStr) throws DateTimeParseException {
        if (dateStr == null || dateStr.length() != 10) {
            throw new DateTimeParseException("Invalid date length", dateStr, 0);
        }
        
        if (dateStr.charAt(4) != '-' || dateStr.charAt(7) != '-') {
            throw new DateTimeParseException("Invalid date format", dateStr, 0);
        }
        
        return LocalDate.parse(dateStr, DATE_FORMATTER);
    }
}
