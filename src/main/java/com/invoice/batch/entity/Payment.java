package com.invoice.batch.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "PAYMENT")
@IdClass(PaymentId.class)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Payment {
    
    @Id
    @Column(name = "CUSTOMER_NBR", length = 10, nullable = false)
    private String customerNumber;
    
    @Id
    @Column(name = "INVOICE_NBR", length = 20, nullable = false)
    private String invoiceNumber;
    
    @Column(name = "INVOICE_AMT", precision = 11, scale = 2, nullable = false)
    private BigDecimal invoiceAmount;
    
    @Column(name = "INVOICE_DUE_AMT", precision = 11, scale = 2, nullable = false)
    private BigDecimal invoiceDueAmount;
    
    @Column(name = "INVOICE_DATE", length = 10, nullable = false)
    private String invoiceDate;
    
    @Column(name = "PAYMENT_AMT", precision = 11, scale = 2, nullable = false)
    private BigDecimal paymentAmount;
    
    @Column(name = "PAYMENT_DATE", length = 10, nullable = false)
    private String paymentDate;
}
