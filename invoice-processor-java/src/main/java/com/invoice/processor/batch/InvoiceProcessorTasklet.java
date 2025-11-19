package com.invoice.processor.batch;

import com.invoice.processor.model.InvoiceRecord;
import com.invoice.processor.service.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.core.StepContribution;
import org.springframework.batch.core.scope.context.ChunkContext;
import org.springframework.batch.core.step.tasklet.Tasklet;
import org.springframework.batch.repeat.RepeatStatus;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.math.BigDecimal;

@Component
@RequiredArgsConstructor
@Slf4j
public class InvoiceProcessorTasklet implements Tasklet {
    
    private final InvoiceCacheService invoiceCacheService;
    private final CsvParserService csvParserService;
    private final ValidationService validationService;
    private final TemporalRoutingService temporalRoutingService;
    private final PaymentService paymentService;
    private final TaxCalculationService taxCalculationService;
    private final FileWriterService fileWriterService;
    
    private static final int MAX_INPUT_RECORDS = 3000;
    private static final String INPUT_FILE = "invoice_input.dat";
    
    @Override
    public RepeatStatus execute(StepContribution contribution, ChunkContext chunkContext) throws Exception {
        log.info("Starting invoice processing...");
        
        int recordCount = 0;
        
        try (BufferedReader reader = new BufferedReader(new FileReader(INPUT_FILE))) {
            String line;
            
            while ((line = reader.readLine()) != null) {
                recordCount++;
                
                if (recordCount > MAX_INPUT_RECORDS) {
                    String fatalError = "ABORT: Input file exceeds 3000 records";
                    log.error(fatalError);
                    fileWriterService.writeError(new InvoiceRecord(line), fatalError);
                    throw new RuntimeException(fatalError);
                }
                
                processRecord(line);
            }
        }
        
        log.info("Processed {} records successfully", recordCount);
        return RepeatStatus.FINISHED;
    }
    
    private void processRecord(String line) {
        InvoiceRecord record = null;
        
        try {
            record = csvParserService.parseCsvLine(line);
            
            String validationError = validationService.validateRecord(record);
            if (validationError != null) {
                fileWriterService.writeError(record, validationError);
                return;
            }
            
            if (!invoiceCacheService.invoiceExists(record.getCustomerNumber(), record.getInvoiceNumber())) {
                fileWriterService.writeError(record, "ERROR: Invoice not found in array");
                return;
            }
            
            routeByDate(record);
            
            handlePayment(record);
            
        } catch (Exception e) {
            log.error("Error processing record: {}", e.getMessage(), e);
            try {
                if (record == null) {
                    record = new InvoiceRecord(line);
                }
                fileWriterService.writeError(record, "ERROR: " + e.getMessage());
            } catch (IOException ioException) {
                log.error("Failed to write error record", ioException);
            }
        }
    }
    
    private void routeByDate(InvoiceRecord record) throws IOException {
        TemporalRoutingService.DateCategory category = 
                temporalRoutingService.categorizeDate(record.getInvoiceDate());
        
        switch (category) {
            case CURRENT:
                fileWriterService.writeCurrent(record);
                break;
            case OLDER:
                fileWriterService.writeOlder(record);
                break;
            case FUTURE:
                fileWriterService.writeFuture(record);
                break;
        }
    }
    
    private void handlePayment(InvoiceRecord record) throws IOException {
        if (record.getPaymentAmount().compareTo(BigDecimal.ZERO) > 0) {
            try {
                paymentService.upsertPayment(record);
                
                BigDecimal vatAmount = taxCalculationService.calculateVAT(
                        record.getCustomerNumber(), 
                        record.getInvoiceNumber());
                
                fileWriterService.writeTax(record, vatAmount);
                
            } catch (Exception e) {
                log.error("Error handling payment: {}", e.getMessage(), e);
                fileWriterService.writeError(record, "ERROR: Payment upsert failed - " + e.getMessage());
            }
        }
    }
}
