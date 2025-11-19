package com.invoice.processor.service;

import com.invoice.processor.model.InvoiceRecord;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

@Service
@RequiredArgsConstructor
@Slf4j
public class CsvParserService {
    
    private final ValidationService validationService;
    
    public InvoiceRecord parseCsvLine(String line) throws Exception {
        if (line == null || line.trim().isEmpty()) {
            throw new Exception("Empty line");
        }
        
        if (line.length() != 79) {
            throw new Exception("Invalid record length: expected 79 characters, got " + line.length());
        }
        
        String[] fields = line.split(",", -1);
        
        if (fields.length != 7) {
            throw new Exception("Invalid CSV format: expected 7 fields, got " + fields.length);
        }
        
        InvoiceRecord record = new InvoiceRecord(line);
        
        try {
            record.setCustomerNumber(fields[0].trim());
            record.setInvoiceNumber(fields[1].trim());
            record.setInvoiceAmount(new BigDecimal(fields[2].trim()));
            record.setInvoiceDueAmount(new BigDecimal(fields[3].trim()));
            record.setInvoiceDate(validationService.parseDate(fields[4].trim()));
            record.setPaymentAmount(new BigDecimal(fields[5].trim()));
            record.setPaymentDate(validationService.parseDate(fields[6].trim()));
        } catch (NumberFormatException e) {
            throw new Exception("Invalid number format: " + e.getMessage());
        } catch (DateTimeParseException e) {
            throw new Exception("Invalid date format: " + e.getMessage());
        }
        
        return record;
    }
}
