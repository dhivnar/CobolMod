package com.invoice.processor.repository;

import com.invoice.processor.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {
    
    Optional<Payment> findByCustomerNumberAndInvoiceNumber(String customerNumber, String invoiceNumber);
    
    @Modifying
    @Query("DELETE FROM Payment p WHERE p.customerNumber = :customerNumber AND p.invoiceNumber = :invoiceNumber")
    void deleteByCustomerNumberAndInvoiceNumber(@Param("customerNumber") String customerNumber, 
                                                 @Param("invoiceNumber") String invoiceNumber);
    
    boolean existsByCustomerNumberAndInvoiceNumber(String customerNumber, String invoiceNumber);
}
