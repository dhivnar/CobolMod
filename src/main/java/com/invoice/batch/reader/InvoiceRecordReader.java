package com.invoice.batch.reader;

import com.invoice.batch.model.InvoiceRecord;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.LineMapper;
import org.springframework.core.io.FileSystemResource;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
@Slf4j
public class InvoiceRecordReader extends FlatFileItemReader<InvoiceRecord> {
    
    public InvoiceRecordReader() {
        setLineMapper(new InvoiceLineMapper());
    }
    
    public void setInputFile(String filePath) {
        setResource(new FileSystemResource(filePath));
    }
    
    private static class InvoiceLineMapper implements LineMapper<InvoiceRecord> {
        
        @Override
        public InvoiceRecord mapLine(String line, int lineNumber) {
            try {
                String[] fields = line.split(",", -1);
                
                if (fields.length < 7) {
                    log.warn("Line {} has insufficient fields: {}", lineNumber, fields.length);
                    InvoiceRecord record = new InvoiceRecord();
                    record.setErrorMessage("ERROR: Insufficient fields in CSV");
                    return record;
                }
                
                InvoiceRecord record = new InvoiceRecord();
                record.setCustomerNumber(fields[0].trim());
                record.setInvoiceNumber(fields[1].trim());
                
                try {
                    record.setInvoiceAmount(new BigDecimal(fields[2].trim()));
                } catch (NumberFormatException e) {
                    log.warn("Invalid invoice amount on line {}: {}", lineNumber, fields[2]);
                    record.setInvoiceAmount(BigDecimal.ZERO);
                }
                
                try {
                    record.setInvoiceDueAmount(new BigDecimal(fields[3].trim()));
                } catch (NumberFormatException e) {
                    log.warn("Invalid invoice due amount on line {}: {}", lineNumber, fields[3]);
                    record.setInvoiceDueAmount(BigDecimal.ZERO);
                }
                
                record.setInvoiceDate(fields[4].trim());
                
                try {
                    record.setPaymentAmount(new BigDecimal(fields[5].trim()));
                } catch (NumberFormatException e) {
                    log.warn("Invalid payment amount on line {}: {}", lineNumber, fields[5]);
                    record.setPaymentAmount(BigDecimal.ZERO);
                }
                
                record.setPaymentDate(fields[6].trim());
                
                return record;
            } catch (Exception e) {
                log.error("Error parsing line {}: {}", lineNumber, line, e);
                InvoiceRecord record = new InvoiceRecord();
                record.setErrorMessage("ERROR: Failed to parse CSV line");
                return record;
            }
        }
    }
}
