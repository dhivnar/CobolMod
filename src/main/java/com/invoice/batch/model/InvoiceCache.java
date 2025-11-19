package com.invoice.batch.model;

import lombok.Data;

import java.util.HashMap;
import java.util.Map;

@Data
public class InvoiceCache {
    private Map<String, Boolean> invoiceMap = new HashMap<>();
    
    public void addInvoice(String customerNumber, String invoiceNumber) {
        String key = createKey(customerNumber, invoiceNumber);
        invoiceMap.put(key, true);
    }
    
    public boolean exists(String customerNumber, String invoiceNumber) {
        String key = createKey(customerNumber, invoiceNumber);
        return invoiceMap.containsKey(key);
    }
    
    private String createKey(String customerNumber, String invoiceNumber) {
        return customerNumber + "|" + invoiceNumber;
    }
    
    public int size() {
        return invoiceMap.size();
    }
}
