package com.invoice.processor.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "PAYMENT")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Payment {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "CUSTOMER_NBR", length = 10, nullable = false)
    private String customerNumber;
    
    @Column(name = "INVOICE_NBR", length = 20, nullable = false)
    private String invoiceNumber;
    
    @Column(name = "INVOICE_AMT", precision = 11, scale = 2, nullable = false)
    private BigDecimal invoiceAmount;
    
    @Column(name = "INVOICE_DUE_AMT", precision = 11, scale = 2, nullable = false)
    private BigDecimal invoiceDueAmount;
    
    @Column(name = "INVOICE_DATE", nullable = false)
    private LocalDate invoiceDate;
    
    @Column(name = "PAYMENT_AMT", precision = 11, scale = 2, nullable = false)
    private BigDecimal paymentAmount;
    
    @Column(name = "PAYMENT_DATE", nullable = false)
    private LocalDate paymentDate;
}
