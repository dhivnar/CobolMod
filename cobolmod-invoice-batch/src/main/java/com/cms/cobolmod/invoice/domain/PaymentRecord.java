package com.cms.cobolmod.invoice.domain;

import com.cms.cobolmod.common.Money;

public class PaymentRecord {
    private String customerNumber;
    private String invoiceNumber;
    private Money invoiceAmount;
    private Money invoiceDueAmount;
    private String invoiceDate;
    private Money paymentAmount;
    private String paymentDate;
    private String bankName;
    
    public PaymentRecord() {
    }
    
    public PaymentRecord(String customerNumber, String invoiceNumber, Money invoiceAmount,
                        Money invoiceDueAmount, String invoiceDate, Money paymentAmount,
                        String paymentDate, String bankName) {
        this.customerNumber = customerNumber;
        this.invoiceNumber = invoiceNumber;
        this.invoiceAmount = invoiceAmount;
        this.invoiceDueAmount = invoiceDueAmount;
        this.invoiceDate = invoiceDate;
        this.paymentAmount = paymentAmount;
        this.paymentDate = paymentDate;
        this.bankName = bankName;
    }
    
    public String getCustomerNumber() {
        return customerNumber;
    }
    
    public void setCustomerNumber(String customerNumber) {
        this.customerNumber = customerNumber;
    }
    
    public String getInvoiceNumber() {
        return invoiceNumber;
    }
    
    public void setInvoiceNumber(String invoiceNumber) {
        this.invoiceNumber = invoiceNumber;
    }
    
    public Money getInvoiceAmount() {
        return invoiceAmount;
    }
    
    public void setInvoiceAmount(Money invoiceAmount) {
        this.invoiceAmount = invoiceAmount;
    }
    
    public Money getInvoiceDueAmount() {
        return invoiceDueAmount;
    }
    
    public void setInvoiceDueAmount(Money invoiceDueAmount) {
        this.invoiceDueAmount = invoiceDueAmount;
    }
    
    public String getInvoiceDate() {
        return invoiceDate;
    }
    
    public void setInvoiceDate(String invoiceDate) {
        this.invoiceDate = invoiceDate;
    }
    
    public Money getPaymentAmount() {
        return paymentAmount;
    }
    
    public void setPaymentAmount(Money paymentAmount) {
        this.paymentAmount = paymentAmount;
    }
    
    public String getPaymentDate() {
        return paymentDate;
    }
    
    public void setPaymentDate(String paymentDate) {
        this.paymentDate = paymentDate;
    }
    
    public String getBankName() {
        return bankName;
    }
    
    public void setBankName(String bankName) {
        this.bankName = bankName;
    }
}
