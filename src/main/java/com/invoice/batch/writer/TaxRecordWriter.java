package com.invoice.batch.writer;

import com.invoice.batch.model.TaxRecord;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

@Component
@Slf4j
public class TaxRecordWriter {
    
    public void writeTaxRecords(List<TaxRecord> taxRecords, String taxFile) throws IOException {
        log.info("Writing {} tax records to {}", taxRecords.size(), taxFile);
        
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(taxFile))) {
            for (TaxRecord record : taxRecords) {
                String line = record.toCsvString();
                writer.write(line);
                writer.newLine();
            }
        }
        
        log.info("Successfully wrote {} tax records", taxRecords.size());
    }
}
