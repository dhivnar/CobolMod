package com.cms.cobolmod.invoice.service;

import com.cms.cobolmod.common.DateUtils;
import com.cms.cobolmod.invoice.domain.*;
import com.cms.cobolmod.invoice.repository.PaymentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Map;

@Service
public class InvoiceProcessingService {
    private static final Logger logger = LoggerFactory.getLogger(InvoiceProcessingService.class);
    
    private final InvoiceValidationService validationService;
    private final TaxCalculationService taxService;
    private final PaymentRepository paymentRepository;
    
    public InvoiceProcessingService(InvoiceValidationService validationService,
                                   TaxCalculationService taxService,
                                   PaymentRepository paymentRepository) {
        this.validationService = validationService;
        this.taxService = taxService;
        this.paymentRepository = paymentRepository;
    }
    
    public ProcessingResult processInvoice(InvoiceRecord record, 
                                          Map<InvoiceKey, InvoiceSnapshot> invoiceCache,
                                          LocalDate systemDate) {
        String validationError = validationService.validate(record);
        if (validationError != null) {
            return ProcessingResult.error(record, validationError);
        }
        
        InvoiceKey key = new InvoiceKey(record.getCustomerNumber(), record.getInvoiceNumber());
        if (!invoiceCache.containsKey(key)) {
            return ProcessingResult.error(record, "ERROR: Invoice not found in array");
        }
        
        DateCategory dateCategory = categorizeByDate(record.getInvoiceDate(), systemDate);
        
        TaxResult taxResult = null;
        if (record.getPaymentAmount().isPositive()) {
            try {
                PaymentRecord payment = createPaymentRecord(record);
                paymentRepository.upsertPayment(payment);
                
                taxResult = taxService.calculateTax(
                    record.getCustomerNumber(),
                    record.getInvoiceNumber(),
                    record.getPaymentAmount()
                );
                
                if (!taxResult.isSuccess()) {
                    return ProcessingResult.error(record, "ERROR: Tax module failure");
                }
            } catch (DataAccessException e) {
                logger.error("Payment upsert failed", e);
                return ProcessingResult.error(record, "ERROR: Payment upsert failed");
            }
        }
        
        return ProcessingResult.success(record, dateCategory, taxResult);
    }
    
    private DateCategory categorizeByDate(String invoiceDate, LocalDate systemDate) {
        String systemDateStr = DateUtils.formatYyyyMmDd(systemDate);
        
        if (invoiceDate.equals(systemDateStr)) {
            return DateCategory.CURRENT;
        } else if (DateUtils.compareAsNumeric(invoiceDate, systemDateStr) < 0) {
            return DateCategory.OLDER;
        } else {
            return DateCategory.FUTURE;
        }
    }
    
    private PaymentRecord createPaymentRecord(InvoiceRecord invoice) {
        return new PaymentRecord(
            invoice.getCustomerNumber(),
            invoice.getInvoiceNumber(),
            invoice.getInvoiceAmount(),
            invoice.getInvoiceDueAmount(),
            invoice.getInvoiceDate(),
            invoice.getPaymentAmount(),
            invoice.getPaymentDate(),
            null
        );
    }
    
    public enum DateCategory {
        CURRENT, OLDER, FUTURE
    }
    
    public static class ProcessingResult {
        private final InvoiceRecord record;
        private final boolean success;
        private final String errorMessage;
        private final DateCategory dateCategory;
        private final TaxResult taxResult;
        
        private ProcessingResult(InvoiceRecord record, boolean success, String errorMessage,
                                DateCategory dateCategory, TaxResult taxResult) {
            this.record = record;
            this.success = success;
            this.errorMessage = errorMessage;
            this.dateCategory = dateCategory;
            this.taxResult = taxResult;
        }
        
        public static ProcessingResult success(InvoiceRecord record, DateCategory dateCategory, 
                                              TaxResult taxResult) {
            return new ProcessingResult(record, true, null, dateCategory, taxResult);
        }
        
        public static ProcessingResult error(InvoiceRecord record, String errorMessage) {
            return new ProcessingResult(record, false, errorMessage, null, null);
        }
        
        public InvoiceRecord getRecord() {
            return record;
        }
        
        public boolean isSuccess() {
            return success;
        }
        
        public String getErrorMessage() {
            return errorMessage;
        }
        
        public DateCategory getDateCategory() {
            return dateCategory;
        }
        
        public TaxResult getTaxResult() {
            return taxResult;
        }
    }
}
