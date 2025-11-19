package com.invoice.batch.repository;

import com.invoice.batch.entity.Payment;
import com.invoice.batch.entity.PaymentId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, PaymentId> {
    
    boolean existsByCustomerNumberAndInvoiceNumber(String customerNumber, String invoiceNumber);
    
    void deleteByCustomerNumberAndInvoiceNumber(String customerNumber, String invoiceNumber);
}
