package com.cms.cobolmod.invoice.service;

import com.cms.cobolmod.common.CsvParser;
import com.cms.cobolmod.common.Money;
import com.cms.cobolmod.invoice.domain.InvoiceRecord;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class InvoiceParsingService {
    private static final int EXPECTED_FIELD_COUNT = 7;
    
    public InvoiceRecord parse(String line) {
        String[] fields = CsvParser.parseLine(line, EXPECTED_FIELD_COUNT);
        
        InvoiceRecord record = new InvoiceRecord();
        record.setRawLine(line);
        record.setCustomerNumber(fields[0].trim());
        record.setInvoiceNumber(fields[1].trim());
        record.setInvoiceAmount(Money.of(new BigDecimal(fields[2].trim())));
        record.setInvoiceDueAmount(Money.of(new BigDecimal(fields[3].trim())));
        record.setInvoiceDate(fields[4].trim());
        record.setPaymentAmount(Money.of(new BigDecimal(fields[5].trim())));
        record.setPaymentDate(fields[6].trim());
        
        return record;
    }
}
