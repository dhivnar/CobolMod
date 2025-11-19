package com.invoice.processor.batch;

import com.invoice.processor.service.FileWriterService;
import com.invoice.processor.service.InvoiceCacheService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.core.step.tasklet.Tasklet;
import org.springframework.batch.repeat.RepeatStatus;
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
    private final FileWriterService fileWriterService;
    private final InvoiceProcessorTasklet invoiceProcessorTasklet;
    
    @Bean
    public Job invoiceProcessingJob(JobRepository jobRepository, 
                                     Step initializationStep,
                                     Step loadInvoiceArrayStep,
                                     Step processInputFileStep,
                                     Step wrapUpStep) {
        return new JobBuilder("invoiceProcessingJob", jobRepository)
                .start(initializationStep)
                .next(loadInvoiceArrayStep)
                .next(processInputFileStep)
                .next(wrapUpStep)
                .build();
    }
    
    @Bean
    public Step initializationStep(JobRepository jobRepository, 
                                     PlatformTransactionManager transactionManager) {
        return new StepBuilder("initializationStep", jobRepository)
                .tasklet(initializationTasklet(), transactionManager)
                .build();
    }
    
    @Bean
    public Step loadInvoiceArrayStep(JobRepository jobRepository,
                                       PlatformTransactionManager transactionManager) {
        return new StepBuilder("loadInvoiceArrayStep", jobRepository)
                .tasklet(loadInvoiceArrayTasklet(), transactionManager)
                .build();
    }
    
    @Bean
    public Step processInputFileStep(JobRepository jobRepository,
                                       PlatformTransactionManager transactionManager) {
        return new StepBuilder("processInputFileStep", jobRepository)
                .tasklet(invoiceProcessorTasklet, transactionManager)
                .build();
    }
    
    @Bean
    public Step wrapUpStep(JobRepository jobRepository,
                            PlatformTransactionManager transactionManager) {
        return new StepBuilder("wrapUpStep", jobRepository)
                .tasklet(wrapUpTasklet(), transactionManager)
                .build();
    }
    
    @Bean
    public Tasklet initializationTasklet() {
        return (contribution, chunkContext) -> {
            log.info("Phase 1: Initialization - Opening output files and capturing system date");
            fileWriterService.initializeWriters();
            log.info("System date: {}", java.time.LocalDate.now());
            return RepeatStatus.FINISHED;
        };
    }
    
    @Bean
    public Tasklet loadInvoiceArrayTasklet() {
        return (contribution, chunkContext) -> {
            log.info("Phase 2: Loading invoice reference data into memory");
            invoiceCacheService.loadInvoiceCache();
            log.info("Loaded {} invoices into cache", invoiceCacheService.getCacheSize());
            return RepeatStatus.FINISHED;
        };
    }
    
    @Bean
    public Tasklet wrapUpTasklet() {
        return (contribution, chunkContext) -> {
            log.info("Phase 5: Cleanup - Closing all output files");
            fileWriterService.closeWriters();
            log.info("All files closed successfully");
            return RepeatStatus.FINISHED;
        };
    }
}
