package com.invoice.batch.config;

import com.invoice.batch.model.InvoiceCache;
import com.invoice.batch.model.InvoiceRecord;
import com.invoice.batch.processor.InvoiceRecordProcessor;
import com.invoice.batch.reader.InvoiceRecordReader;
import com.invoice.batch.service.InvoiceCacheService;
import com.invoice.batch.writer.InvoiceRecordWriter;
import com.invoice.batch.writer.TaxRecordWriter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.launch.support.RunIdIncrementer;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.retry.annotation.EnableRetry;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
@EnableRetry
@RequiredArgsConstructor
@Slf4j
public class BatchConfiguration {
    
    private final InvoiceCacheService invoiceCacheService;
    private final InvoiceRecordProcessor processor;
    private final InvoiceRecordWriter writer;
    private final TaxRecordWriter taxWriter;
    
    @Value("${invoice.input.file:invoice_input.dat}")
    private String inputFile;
    
    @Value("${invoice.output.error:invoice_error.dat}")
    private String errorFile;
    
    @Value("${invoice.output.current:invoice_current.dat}")
    private String currentFile;
    
    @Value("${invoice.output.older:invoice_older.dat}")
    private String olderFile;
    
    @Value("${invoice.output.future:invoice_future.dat}")
    private String futureFile;
    
    @Value("${invoice.output.tax:invoice_tax.dat}")
    private String taxFile;
    
    @Bean
    public Job invoiceProcessingJob(JobRepository jobRepository, Step loadInvoiceStep, Step processInvoiceStep) {
        return new JobBuilder("invoiceProcessingJob", jobRepository)
                .incrementer(new RunIdIncrementer())
                .start(loadInvoiceStep)
                .next(processInvoiceStep)
                .build();
    }
    
    @Bean
    public Step loadInvoiceStep(JobRepository jobRepository, PlatformTransactionManager transactionManager) {
        return new StepBuilder("loadInvoiceStep", jobRepository)
                .tasklet((contribution, chunkContext) -> {
                    log.info("Starting invoice cache load step");
                    InvoiceCache cache = invoiceCacheService.loadInvoiceCache();
                    processor.setInvoiceCache(cache);
                    log.info("Invoice cache loaded with {} records", cache.size());
                    return org.springframework.batch.repeat.RepeatStatus.FINISHED;
                }, transactionManager)
                .build();
    }
    
    @Bean
    public Step processInvoiceStep(JobRepository jobRepository, PlatformTransactionManager transactionManager) {
        return new StepBuilder("processInvoiceStep", jobRepository)
                .<InvoiceRecord, InvoiceRecord>chunk(10, transactionManager)
                .reader(invoiceRecordReader())
                .processor(processor)
                .writer(writer)
                .listener(new StepExecutionListenerImpl())
                .build();
    }
    
    @Bean
    public InvoiceRecordReader invoiceRecordReader() {
        InvoiceRecordReader reader = new InvoiceRecordReader();
        reader.setInputFile(inputFile);
        return reader;
    }
    
    private class StepExecutionListenerImpl implements org.springframework.batch.core.StepExecutionListener {
        
        @Override
        public void beforeStep(org.springframework.batch.core.StepExecution stepExecution) {
            try {
                log.info("Opening output file writers");
                writer.openWriters(errorFile, currentFile, olderFile, futureFile);
            } catch (Exception e) {
                log.error("Failed to open output writers", e);
                throw new RuntimeException("Failed to open output writers", e);
            }
        }
        
        @Override
        public org.springframework.batch.core.ExitStatus afterStep(org.springframework.batch.core.StepExecution stepExecution) {
            try {
                log.info("Closing output file writers");
                writer.closeWriters();
                
                log.info("Writing tax records");
                taxWriter.writeTaxRecords(processor.getTaxRecords(), taxFile);
                
                log.info("Invoice processing completed successfully");
            } catch (Exception e) {
                log.error("Failed to close writers or write tax records", e);
                throw new RuntimeException("Failed to close writers or write tax records", e);
            }
            return org.springframework.batch.core.ExitStatus.COMPLETED;
        }
    }
}
