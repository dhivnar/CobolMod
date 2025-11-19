package com.invoice.batch.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InvoiceId implements Serializable {
    private String customerNumber;
    private String invoiceNumber;
}
