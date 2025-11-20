package com.cms.cobolmod.invoice.repository;

import com.cms.cobolmod.invoice.domain.InvoiceConstants;
import com.cms.cobolmod.invoice.domain.PaymentRecord;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.SQLErrorCodeSQLExceptionTranslator;
import org.springframework.stereotype.Repository;

import java.sql.SQLException;

@Repository
public class PaymentRepository {
    private static final Logger logger = LoggerFactory.getLogger(PaymentRepository.class);
    private final JdbcTemplate jdbcTemplate;
    
    public PaymentRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
    
    public void upsertPayment(PaymentRecord payment) {
        int retryCount = 0;
        DataAccessException lastException = null;
        
        while (retryCount <= InvoiceConstants.MAX_RETRY_ATTEMPTS) {
            try {
                performUpsert(payment);
                return;
            } catch (DataAccessException e) {
                lastException = e;
                
                if (isDeadlockOrRollback(e)) {
                    retryCount++;
                    if (retryCount <= InvoiceConstants.MAX_RETRY_ATTEMPTS) {
                        logger.warn("Deadlock/rollback detected, retry attempt {} of {}", 
                            retryCount, InvoiceConstants.MAX_RETRY_ATTEMPTS);
                        try {
                            Thread.sleep(InvoiceConstants.DEADLOCK_RETRY_SECONDS * 1000L);
                        } catch (InterruptedException ie) {
                            Thread.currentThread().interrupt();
                            throw new RuntimeException("Interrupted during retry delay", ie);
                        }
                    }
                } else {
                    throw e;
                }
            }
        }
        
        throw lastException;
    }
    
    private boolean isDeadlockOrRollback(DataAccessException e) {
        Throwable cause = e.getCause();
        if (cause instanceof SQLException) {
            SQLException sqlException = (SQLException) cause;
            int errorCode = sqlException.getErrorCode();
            return errorCode == InvoiceConstants.DEADLOCK_SQLCODE || 
                   errorCode == InvoiceConstants.ROLLBACK_SQLCODE;
        }
        return false;
    }
    
    private void performUpsert(PaymentRecord payment) {
        boolean exists = checkPaymentExists(payment.getCustomerNumber(), payment.getInvoiceNumber());
        
        if (exists) {
            deletePayment(payment.getCustomerNumber(), payment.getInvoiceNumber());
        }
        
        insertPayment(payment);
    }
    
    private boolean checkPaymentExists(String customerNumber, String invoiceNumber) {
        String sql = "SELECT 1 FROM PAYMENT WHERE CUSTOMER_NBR = ? AND INVOICE_NBR = ?";
        try {
            jdbcTemplate.queryForObject(sql, Integer.class, customerNumber, invoiceNumber);
            return true;
        } catch (EmptyResultDataAccessException e) {
            return false;
        }
    }
    
    private void deletePayment(String customerNumber, String invoiceNumber) {
        String sql = "DELETE FROM PAYMENT WHERE CUSTOMER_NBR = ? AND INVOICE_NBR = ?";
        jdbcTemplate.update(sql, customerNumber, invoiceNumber);
    }
    
    private void insertPayment(PaymentRecord payment) {
        String sql = "INSERT INTO PAYMENT " +
                    "(CUSTOMER_NBR, INVOICE_NBR, INVOICE_AMT, INVOICE_DUE_AMT, " +
                    "INVOICE_DATE, PAYMENT_AMT, PAYMENT_DATE) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        jdbcTemplate.update(sql,
            payment.getCustomerNumber(),
            payment.getInvoiceNumber(),
            payment.getInvoiceAmount().getAmount(),
            payment.getInvoiceDueAmount().getAmount(),
            payment.getInvoiceDate(),
            payment.getPaymentAmount().getAmount(),
            payment.getPaymentDate()
        );
    }
}
