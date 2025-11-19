package com.invoice.batch.repository;

import com.invoice.batch.entity.Invoice;
import com.invoice.batch.entity.InvoiceId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InvoiceRepository extends JpaRepository<Invoice, InvoiceId> {
    
    @Query("SELECT i FROM Invoice i ORDER BY i.customerNumber, i.invoiceNumber")
    List<Invoice> findAllOrderedByCustomerAndInvoice();
}
