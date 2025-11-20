package com.cms.cobolmod.invoice.domain;

import java.util.Objects;

public class InvoiceKey {
    private final String customerNumber;
    private final String invoiceNumber;
    
    public InvoiceKey(String customerNumber, String invoiceNumber) {
        this.customerNumber = customerNumber;
        this.invoiceNumber = invoiceNumber;
    }
    
    public String getCustomerNumber() {
        return customerNumber;
    }
    
    public String getInvoiceNumber() {
        return invoiceNumber;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        InvoiceKey that = (InvoiceKey) o;
        return Objects.equals(customerNumber, that.customerNumber) &&
               Objects.equals(invoiceNumber, that.invoiceNumber);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(customerNumber, invoiceNumber);
    }
}
