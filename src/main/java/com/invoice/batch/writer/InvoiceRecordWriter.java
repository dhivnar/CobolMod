package com.invoice.batch.writer;

import com.invoice.batch.model.InvoiceRecord;
import com.invoice.batch.model.RecordRoute;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.item.Chunk;
import org.springframework.batch.item.ItemWriter;
import org.springframework.stereotype.Component;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

@Component
@Slf4j
public class InvoiceRecordWriter implements ItemWriter<InvoiceRecord> {
    
    private BufferedWriter errorWriter;
    private BufferedWriter currentWriter;
    private BufferedWriter olderWriter;
    private BufferedWriter futureWriter;
    
    public void openWriters(String errorFile, String currentFile, String olderFile, String futureFile) throws IOException {
        errorWriter = new BufferedWriter(new FileWriter(errorFile));
        currentWriter = new BufferedWriter(new FileWriter(currentFile));
        olderWriter = new BufferedWriter(new FileWriter(olderFile));
        futureWriter = new BufferedWriter(new FileWriter(futureFile));
        log.info("Opened all output file writers");
    }
    
    public void closeWriters() throws IOException {
        if (errorWriter != null) {
            errorWriter.close();
        }
        if (currentWriter != null) {
            currentWriter.close();
        }
        if (olderWriter != null) {
            olderWriter.close();
        }
        if (futureWriter != null) {
            futureWriter.close();
        }
        log.info("Closed all output file writers");
    }
    
    @Override
    public void write(Chunk<? extends InvoiceRecord> chunk) throws Exception {
        for (InvoiceRecord record : chunk) {
            if (record.getRoute() == RecordRoute.ERROR) {
                writeError(record);
            } else if (record.getRoute() == RecordRoute.CURRENT) {
                writeCurrent(record);
            } else if (record.getRoute() == RecordRoute.OLDER) {
                writeOlder(record);
            } else if (record.getRoute() == RecordRoute.FUTURE) {
                writeFuture(record);
            }
        }
    }
    
    private void writeError(InvoiceRecord record) throws IOException {
        String line = record.toErrorString();
        errorWriter.write(line);
        errorWriter.newLine();
        errorWriter.flush();
        log.debug("Wrote error record: {}", record.getInvoiceNumber());
    }
    
    private void writeCurrent(InvoiceRecord record) throws IOException {
        String line = record.toCsvString();
        currentWriter.write(line);
        currentWriter.newLine();
        currentWriter.flush();
        log.debug("Wrote current record: {}", record.getInvoiceNumber());
    }
    
    private void writeOlder(InvoiceRecord record) throws IOException {
        String line = record.toCsvString();
        olderWriter.write(line);
        olderWriter.newLine();
        olderWriter.flush();
        log.debug("Wrote older record: {}", record.getInvoiceNumber());
    }
    
    private void writeFuture(InvoiceRecord record) throws IOException {
        String line = record.toCsvString();
        futureWriter.write(line);
        futureWriter.newLine();
        futureWriter.flush();
        log.debug("Wrote future record: {}", record.getInvoiceNumber());
    }
}
