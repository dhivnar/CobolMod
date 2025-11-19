package com.invoice.processor.service;

import com.invoice.processor.model.InvoiceRecord;
import com.invoice.processor.model.Payment;
import com.invoice.processor.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DeadlockLoserDataAccessException;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentService {
    
    private final PaymentRepository paymentRepository;
    
    @Transactional
    @Retryable(
        retryFor = {DeadlockLoserDataAccessException.class},
        maxAttempts = 3,
        backoff = @Backoff(delay = 30000)
    )
    public void upsertPayment(InvoiceRecord record) {
        String customerNumber = record.getCustomerNumber();
        String invoiceNumber = record.getInvoiceNumber();
        
        log.debug("Upserting payment for customer: {}, invoice: {}", customerNumber, invoiceNumber);
        
        boolean exists = paymentRepository.existsByCustomerNumberAndInvoiceNumber(
                customerNumber, invoiceNumber);
        
        if (exists) {
            log.debug("Payment exists, deleting old record");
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
        
        paymentRepository.save(payment);
        log.debug("Payment upserted successfully");
    }
}
