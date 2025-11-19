package com.invoice.batch.service;

import com.invoice.batch.entity.Payment;
import com.invoice.batch.model.InvoiceRecord;
import com.invoice.batch.repository.PaymentRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DeadlockLoserDataAccessException;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentService {
    
    private final PaymentRepository paymentRepository;
    
    @Transactional
    @Retryable(
        retryFor = {DeadlockLoserDataAccessException.class},
        maxAttempts = 4,
        backoff = @Backoff(delay = 30000)
    )
    public void upsertPayment(InvoiceRecord record) {
        String customerNumber = record.getCustomerNumber();
        String invoiceNumber = record.getInvoiceNumber();
        
        if (paymentRepository.existsByCustomerNumberAndInvoiceNumber(customerNumber, invoiceNumber)) {
            log.debug("Deleting existing payment for customer {} invoice {}", customerNumber, invoiceNumber);
            paymentRepository.deleteByCustomerNumberAndInvoiceNumber(customerNumber, invoiceNumber);
            paymentRepository.flush();
        }
        
        Payment payment = new Payment();
        payment.setCustomerNumber(customerNumber);
        payment.setInvoiceNumber(invoiceNumber);
        payment.setInvoiceAmount(record.getInvoiceAmount());
        payment.setInvoiceDueAmount(record.getInvoiceDueAmount());
        payment.setInvoiceDate(record.getInvoiceDate());
        payment.setPaymentAmount(record.getPaymentAmount());
        payment.setPaymentDate(record.getPaymentDate());
        
        log.debug("Inserting payment for customer {} invoice {}", customerNumber, invoiceNumber);
        paymentRepository.save(payment);
    }
}
