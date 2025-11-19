package com.invoice.processor.service;

import com.invoice.processor.model.InvoiceRecord;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Paths;

@Service
@Slf4j
public class FileWriterService {
    
    private BufferedWriter errorWriter;
    private BufferedWriter currentWriter;
    private BufferedWriter olderWriter;
    private BufferedWriter futureWriter;
    private BufferedWriter taxWriter;
    
    public void initializeWriters() throws IOException {
        log.info("Initializing output file writers...");
        errorWriter = new BufferedWriter(new FileWriter("invoice_error.dat"));
        currentWriter = new BufferedWriter(new FileWriter("invoice_current.dat"));
        olderWriter = new BufferedWriter(new FileWriter("invoice_older.dat"));
        futureWriter = new BufferedWriter(new FileWriter("invoice_future.dat"));
        taxWriter = new BufferedWriter(new FileWriter("invoice_tax.dat"));
        log.info("Output file writers initialized");
    }
    
    public void writeError(InvoiceRecord record, String errorMessage) throws IOException {
        String errorLine = record.toCsvString() + "|" + errorMessage;
        errorWriter.write(errorLine);
        errorWriter.newLine();
        errorWriter.flush();
        log.debug("Written error record: {}", errorMessage);
    }
    
    public void writeCurrent(InvoiceRecord record) throws IOException {
        currentWriter.write(record.toCsvString());
        currentWriter.newLine();
        currentWriter.flush();
        log.debug("Written current record");
    }
    
    public void writeOlder(InvoiceRecord record) throws IOException {
        olderWriter.write(record.toCsvString());
        olderWriter.newLine();
        olderWriter.flush();
        log.debug("Written older record");
    }
    
    public void writeFuture(InvoiceRecord record) throws IOException {
        futureWriter.write(record.toCsvString());
        futureWriter.newLine();
        futureWriter.flush();
        log.debug("Written future record");
    }
    
    public void writeTax(InvoiceRecord record, BigDecimal vatAmount) throws IOException {
        String taxLine = record.toCsvString() + "," + vatAmount;
        taxWriter.write(taxLine);
        taxWriter.newLine();
        taxWriter.flush();
        log.debug("Written tax record with VAT: {}", vatAmount);
    }
    
    public void closeWriters() throws IOException {
        log.info("Closing output file writers...");
        if (errorWriter != null) errorWriter.close();
        if (currentWriter != null) currentWriter.close();
        if (olderWriter != null) olderWriter.close();
        if (futureWriter != null) futureWriter.close();
        if (taxWriter != null) taxWriter.close();
        log.info("Output file writers closed");
    }
}
