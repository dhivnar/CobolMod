package com.invoice.batch.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InvoiceRecord {
    private String customerNumber;
    private String invoiceNumber;
    private BigDecimal invoiceAmount;
    private BigDecimal invoiceDueAmount;
    private String invoiceDate;
    private BigDecimal paymentAmount;
    private String paymentDate;
    
    private String errorMessage;
    private RecordRoute route;
    
    public boolean hasError() {
        return errorMessage != null && !errorMessage.isEmpty();
    }
    
    public boolean hasPayment() {
        return paymentAmount != null && paymentAmount.compareTo(BigDecimal.ZERO) > 0;
    }
    
    public String toCsvString() {
        return String.format("%s,%s,%s,%s,%s,%s,%s",
                customerNumber,
                invoiceNumber,
                invoiceAmount,
                invoiceDueAmount,
                invoiceDate,
                paymentAmount,
                paymentDate);
    }
    
    public String toErrorString() {
        return String.format("%s|%s", toCsvString(), errorMessage);
    }
}
