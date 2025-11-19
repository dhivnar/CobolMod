package com.invoice.batch.processor;

import com.invoice.batch.model.InvoiceCache;
import com.invoice.batch.model.InvoiceRecord;
import com.invoice.batch.model.RecordRoute;
import com.invoice.batch.model.TaxRecord;
import com.invoice.batch.service.PaymentService;
import com.invoice.batch.service.TaxCalculationService;
import com.invoice.batch.validator.InvoiceValidator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class InvoiceRecordProcessor implements ItemProcessor<InvoiceRecord, InvoiceRecord> {
    
    private final InvoiceValidator validator;
    private final PaymentService paymentService;
    private final TaxCalculationService taxCalculationService;
    
    private InvoiceCache invoiceCache;
    private final List<TaxRecord> taxRecords = new ArrayList<>();
    private int recordCount = 0;
    private static final int MAX_INPUT_RECORDS = 3000;
    
    public void setInvoiceCache(InvoiceCache cache) {
        this.invoiceCache = cache;
    }
    
    public List<TaxRecord> getTaxRecords() {
        return taxRecords;
    }
    
    @Override
    public InvoiceRecord process(InvoiceRecord record) throws Exception {
        recordCount++;
        
        if (recordCount > MAX_INPUT_RECORDS) {
            log.error("ABORT: Input file exceeds {} records", MAX_INPUT_RECORDS);
            record.setErrorMessage("ABORT: Input file exceeds 3000 records");
            record.setRoute(RecordRoute.ERROR);
            return record;
        }
        
        if (record.hasError()) {
            record.setRoute(RecordRoute.ERROR);
            return record;
        }
        
        String validationError = validator.validate(record);
        if (validationError != null) {
            log.debug("Validation failed for record: {}", validationError);
            record.setErrorMessage(validationError);
            record.setRoute(RecordRoute.ERROR);
            return record;
        }
        
        if (!invoiceCache.exists(record.getCustomerNumber(), record.getInvoiceNumber())) {
            log.debug("Invoice not found in cache: {} - {}", 
                    record.getCustomerNumber(), record.getInvoiceNumber());
            record.setErrorMessage("ERROR: Invoice not found in array");
            record.setRoute(RecordRoute.ERROR);
            return record;
        }
        
        determineRoute(record);
        
        if (record.hasPayment()) {
            try {
                paymentService.upsertPayment(record);
                
                TaxRecord taxRecord = taxCalculationService.calculateTax(record);
                taxRecords.add(taxRecord);
                
                log.debug("Payment processed successfully for customer {} invoice {}", 
                        record.getCustomerNumber(), record.getInvoiceNumber());
            } catch (Exception e) {
                log.error("Error processing payment for customer {} invoice {}", 
                        record.getCustomerNumber(), record.getInvoiceNumber(), e);
                record.setErrorMessage("ERROR: Payment upsert failed");
                record.setRoute(RecordRoute.ERROR);
            }
        }
        
        return record;
    }
    
    private void determineRoute(InvoiceRecord record) {
        LocalDate today = LocalDate.now();
        LocalDate invoiceDate = LocalDate.parse(record.getInvoiceDate(), DateTimeFormatter.ISO_LOCAL_DATE);
        
        if (invoiceDate.isEqual(today)) {
            record.setRoute(RecordRoute.CURRENT);
        } else if (invoiceDate.isBefore(today)) {
            record.setRoute(RecordRoute.OLDER);
        } else {
            record.setRoute(RecordRoute.FUTURE);
        }
    }
}
