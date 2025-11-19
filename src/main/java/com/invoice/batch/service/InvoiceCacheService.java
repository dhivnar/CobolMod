package com.invoice.batch.service;

import com.invoice.batch.entity.Invoice;
import com.invoice.batch.model.InvoiceCache;
import com.invoice.batch.repository.InvoiceRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class InvoiceCacheService {
    
    private final InvoiceRepository invoiceRepository;
    private static final int MAX_INVOICE_RECORDS = 3000;
    
    public InvoiceCache loadInvoiceCache() {
        log.info("Loading invoices from database into cache...");
        
        List<Invoice> invoices = invoiceRepository.findAllOrderedByCustomerAndInvoice();
        InvoiceCache cache = new InvoiceCache();
        
        int count = 0;
        for (Invoice invoice : invoices) {
            if (count >= MAX_INVOICE_RECORDS) {
                log.warn("Maximum invoice records ({}) reached, stopping load", MAX_INVOICE_RECORDS);
                break;
            }
            cache.addInvoice(invoice.getCustomerNumber(), invoice.getInvoiceNumber());
            count++;
        }
        
        log.info("Loaded {} invoices into cache", cache.size());
        return cache;
    }
}
