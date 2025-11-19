package com.invoice.processor.service;

import com.invoice.processor.model.Invoice;
import com.invoice.processor.repository.InvoiceRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class InvoiceCacheService {
    
    private final InvoiceRepository invoiceRepository;
    private final Map<String, Invoice> invoiceCache = new HashMap<>();
    private static final int MAX_RECORDS = 3000;
    
    public void loadInvoiceCache() {
        log.info("Loading invoice reference data into memory cache...");
        invoiceCache.clear();
        
        List<Invoice> invoices = invoiceRepository.findAllOrderedByCustomerAndInvoice();
        
        if (invoices.size() > MAX_RECORDS) {
            log.warn("Invoice table contains {} records, but only loading first {} records", 
                    invoices.size(), MAX_RECORDS);
            invoices = invoices.subList(0, MAX_RECORDS);
        }
        
        for (Invoice invoice : invoices) {
            String key = createKey(invoice.getCustomerNumber(), invoice.getInvoiceNumber());
            invoiceCache.put(key, invoice);
        }
        
        log.info("Loaded {} invoices into memory cache", invoiceCache.size());
    }
    
    public Invoice findInvoice(String customerNumber, String invoiceNumber) {
        String key = createKey(customerNumber, invoiceNumber);
        return invoiceCache.get(key);
    }
    
    public boolean invoiceExists(String customerNumber, String invoiceNumber) {
        return findInvoice(customerNumber, invoiceNumber) != null;
    }
    
    private String createKey(String customerNumber, String invoiceNumber) {
        return customerNumber + "|" + invoiceNumber;
    }
    
    public int getCacheSize() {
        return invoiceCache.size();
    }
}
