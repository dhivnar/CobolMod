package com.invoice.batch.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TaxRecord {
    private String customerNumber;
    private String invoiceNumber;
    private BigDecimal invoiceAmount;
    private BigDecimal invoiceDueAmount;
    private String invoiceDate;
    private BigDecimal paymentAmount;
    private String paymentDate;
    private BigDecimal vatAmount;
    
    public String toCsvString() {
        return String.format("%s,%s,%s,%s,%s,%s,%s,%s",
                customerNumber,
                invoiceNumber,
                invoiceAmount,
                invoiceDueAmount,
                invoiceDate,
                paymentAmount,
                paymentDate,
                vatAmount);
    }
}
