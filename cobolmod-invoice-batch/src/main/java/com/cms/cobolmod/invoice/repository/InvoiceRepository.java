package com.cms.cobolmod.invoice.repository;

import com.cms.cobolmod.common.Money;
import com.cms.cobolmod.invoice.domain.InvoiceConstants;
import com.cms.cobolmod.invoice.domain.InvoiceKey;
import com.cms.cobolmod.invoice.domain.InvoiceSnapshot;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class InvoiceRepository {
    private static final Logger logger = LoggerFactory.getLogger(InvoiceRepository.class);
    private final JdbcTemplate jdbcTemplate;
    
    public InvoiceRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
    
    public Map<InvoiceKey, InvoiceSnapshot> loadAllInvoices() {
        String sql = "SELECT CUSTOMER_NBR, INVOICE_NBR, INVOICE_DATE, INVOICE_AMT, INVOICE_DUE_AMT " +
                    "FROM INVOICE ORDER BY CUSTOMER_NBR, INVOICE_NBR";
        
        List<InvoiceSnapshot> invoices = jdbcTemplate.query(sql, (rs, rowNum) -> {
            String customerNumber = rs.getString("CUSTOMER_NBR");
            String invoiceNumber = rs.getString("INVOICE_NBR");
            String invoiceDate = rs.getString("INVOICE_DATE");
            BigDecimal invoiceAmt = rs.getBigDecimal("INVOICE_AMT");
            BigDecimal invoiceDueAmt = rs.getBigDecimal("INVOICE_DUE_AMT");
            
            return new InvoiceSnapshot(
                customerNumber,
                invoiceNumber,
                invoiceDate,
                Money.of(invoiceAmt),
                Money.of(invoiceDueAmt)
            );
        });
        
        if (invoices.size() > InvoiceConstants.MAX_INPUT_RECORDS) {
            logger.warn("Invoice table contains {} records, exceeding max of {}", 
                invoices.size(), InvoiceConstants.MAX_INPUT_RECORDS);
        }
        
        Map<InvoiceKey, InvoiceSnapshot> invoiceMap = new HashMap<>();
        for (InvoiceSnapshot invoice : invoices) {
            InvoiceKey key = new InvoiceKey(invoice.getCustomerNumber(), invoice.getInvoiceNumber());
            invoiceMap.put(key, invoice);
        }
        
        logger.info("Loaded {} invoices into memory", invoiceMap.size());
        return invoiceMap;
    }
}
