package com.invoice.processor.repository;

import com.invoice.processor.model.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface InvoiceRepository extends JpaRepository<Invoice, Long> {
    
    @Query("SELECT i FROM Invoice i ORDER BY i.customerNumber, i.invoiceNumber")
    List<Invoice> findAllOrderedByCustomerAndInvoice();
    
    Optional<Invoice> findByCustomerNumberAndInvoiceNumber(String customerNumber, String invoiceNumber);
}
