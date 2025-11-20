package com.cms.cobolmod.invoice.domain;

import com.cms.cobolmod.common.Money;
import java.util.Objects;

public class InvoiceRecord {
    private String customerNumber;
    private String invoiceNumber;
    private Money invoiceAmount;
    private Money invoiceDueAmount;
    private String invoiceDate;
    private Money paymentAmount;
    private String paymentDate;
    private String rawLine;
    
    public InvoiceRecord() {
    }
    
    public InvoiceRecord(String customerNumber, String invoiceNumber, Money invoiceAmount,
                        Money invoiceDueAmount, String invoiceDate, Money paymentAmount, 
                        String paymentDate) {
        this.customerNumber = customerNumber;
        this.invoiceNumber = invoiceNumber;
        this.invoiceAmount = invoiceAmount;
        this.invoiceDueAmount = invoiceDueAmount;
        this.invoiceDate = invoiceDate;
        this.paymentAmount = paymentAmount;
        this.paymentDate = paymentDate;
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
    
    public String getRawLine() {
        return rawLine;
    }
    
    public void setRawLine(String rawLine) {
        this.rawLine = rawLine;
    }
    
    public String toCsvString() {
        return String.join(",",
            customerNumber,
            invoiceNumber,
            invoiceAmount.toString(),
            invoiceDueAmount.toString(),
            invoiceDate,
            paymentAmount.toString(),
            paymentDate
        );
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        InvoiceRecord that = (InvoiceRecord) o;
        return Objects.equals(customerNumber, that.customerNumber) &&
               Objects.equals(invoiceNumber, that.invoiceNumber);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(customerNumber, invoiceNumber);
    }
}
