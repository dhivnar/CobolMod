package com.cms.cobolmod.invoice.domain;

import com.cms.cobolmod.common.Money;

public class InvoiceSnapshot {
    private final String customerNumber;
    private final String invoiceNumber;
    private final String invoiceDate;
    private final Money invoiceAmount;
    private final Money invoiceDueAmount;
    
    public InvoiceSnapshot(String customerNumber, String invoiceNumber, String invoiceDate,
                          Money invoiceAmount, Money invoiceDueAmount) {
        this.customerNumber = customerNumber;
        this.invoiceNumber = invoiceNumber;
        this.invoiceDate = invoiceDate;
        this.invoiceAmount = invoiceAmount;
        this.invoiceDueAmount = invoiceDueAmount;
    }
    
    public String getCustomerNumber() {
        return customerNumber;
    }
    
    public String getInvoiceNumber() {
        return invoiceNumber;
    }
    
    public String getInvoiceDate() {
        return invoiceDate;
    }
    
    public Money getInvoiceAmount() {
        return invoiceAmount;
    }
    
    public Money getInvoiceDueAmount() {
        return invoiceDueAmount;
    }
}
