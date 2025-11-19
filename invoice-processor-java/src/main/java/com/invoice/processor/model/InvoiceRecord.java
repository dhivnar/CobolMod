package com.invoice.processor.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InvoiceRecord {
    
    private String customerNumber;
    private String invoiceNumber;
    private BigDecimal invoiceAmount;
    private BigDecimal invoiceDueAmount;
    private LocalDate invoiceDate;
    private BigDecimal paymentAmount;
    private LocalDate paymentDate;
    
    private String rawRecord;
    
    public InvoiceRecord(String rawRecord) {
        this.rawRecord = rawRecord;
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
}
