package com.cms.cobolmod.invoice.batch;

import com.cms.cobolmod.common.CsvParser;
import com.cms.cobolmod.invoice.domain.InvoiceConstants;
import com.cms.cobolmod.invoice.domain.InvoiceKey;
import com.cms.cobolmod.invoice.domain.InvoiceRecord;
import com.cms.cobolmod.invoice.domain.InvoiceSnapshot;
import com.cms.cobolmod.invoice.repository.InvoiceRepository;
import com.cms.cobolmod.invoice.service.InvoiceParsingService;
import com.cms.cobolmod.invoice.service.InvoiceProcessingService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.StepExecution;
import org.springframework.batch.core.StepExecutionListener;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.ItemWriter;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.FlatFileItemWriter;
import org.springframework.batch.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.batch.item.file.builder.FlatFileItemWriterBuilder;
import org.springframework.batch.item.file.transform.PassThroughLineAggregator;
import org.springframework.batch.item.support.ClassifierCompositeItemWriter;
import org.springframework.batch.item.support.builder.ClassifierCompositeItemWriterBuilder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.classify.Classifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.FileSystemResource;
import org.springframework.transaction.PlatformTransactionManager;

import java.io.IOException;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

@Configuration
public class InvoiceBatchConfiguration {
    private static final Logger logger = LoggerFactory.getLogger(InvoiceBatchConfiguration.class);
    
    @Value("${invoice.input.file:invoice_input.dat}")
    private String inputFile;
    
    @Value("${invoice.error.file:invoice_error.dat}")
    private String errorFile;
    
    @Value("${invoice.current.file:invoice_current.dat}")
    private String currentFile;
    
    @Value("${invoice.older.file:invoice_older.dat}")
    private String olderFile;
    
    @Value("${invoice.future.file:invoice_future.dat}")
    private String futureFile;
    
    @Value("${invoice.tax.file:invoice_tax.dat}")
    private String taxFile;
    
    @Bean
    public Job invoiceProcessingJob(JobRepository jobRepository, Step invoiceProcessingStep) {
        return new JobBuilder("invoiceProcessingJob", jobRepository)
            .start(invoiceProcessingStep)
            .build();
    }
    
    @Bean
    public Step invoiceProcessingStep(JobRepository jobRepository,
                                     PlatformTransactionManager transactionManager,
                                     ItemReader<String> reader,
                                     ItemProcessor<String, InvoiceProcessingService.ProcessingResult> processor,
                                     ItemWriter<InvoiceProcessingService.ProcessingResult> writer,
                                     InvoiceRepository invoiceRepository) {
        return new StepBuilder("invoiceProcessingStep", jobRepository)
            .<String, InvoiceProcessingService.ProcessingResult>chunk(10, transactionManager)
            .reader(reader)
            .processor(processor)
            .writer(writer)
            .listener(new InvoiceCacheLoader(invoiceRepository))
            .build();
    }
    
    @Bean
    public FlatFileItemReader<String> reader() {
        return new FlatFileItemReaderBuilder<String>()
            .name("invoiceReader")
            .resource(new FileSystemResource(inputFile))
            .lineMapper((line, lineNumber) -> {
                if (lineNumber > InvoiceConstants.MAX_INPUT_RECORDS) {
                    throw new IllegalStateException("ABORT: Input file exceeds 3000 records");
                }
                return line;
            })
            .build();
    }
    
    @Bean
    public ItemProcessor<String, InvoiceProcessingService.ProcessingResult> processor(
            InvoiceParsingService parsingService,
            InvoiceProcessingService processingService) {
        return line -> {
            try {
                InvoiceRecord record = parsingService.parse(line);
                Map<InvoiceKey, InvoiceSnapshot> cache = InvoiceCacheHolder.getCache();
                LocalDate systemDate = LocalDate.now();
                return processingService.processInvoice(record, cache, systemDate);
            } catch (Exception e) {
                logger.error("Error processing line: {}", line, e);
                InvoiceRecord errorRecord = new InvoiceRecord();
                errorRecord.setRawLine(line);
                return InvoiceProcessingService.ProcessingResult.error(errorRecord, 
                    "ERROR: " + e.getMessage());
            }
        };
    }
    
    @Bean
    public ClassifierCompositeItemWriter<InvoiceProcessingService.ProcessingResult> writer() 
            throws IOException {
        return new ClassifierCompositeItemWriterBuilder<InvoiceProcessingService.ProcessingResult>()
            .classifier(resultClassifier())
            .build();
    }
    
    private Classifier<InvoiceProcessingService.ProcessingResult, ItemWriter<? super InvoiceProcessingService.ProcessingResult>> 
            resultClassifier() throws IOException {
        Map<String, ItemWriter<? super InvoiceProcessingService.ProcessingResult>> writerMap = new HashMap<>();
        writerMap.put("ERROR", errorWriter());
        writerMap.put("CURRENT", currentWriter());
        writerMap.put("OLDER", olderWriter());
        writerMap.put("FUTURE", futureWriter());
        writerMap.put("TAX", taxWriter());
        
        return result -> {
            if (!result.isSuccess()) {
                return writerMap.get("ERROR");
            }
            
            if (result.getTaxResult() != null && result.getTaxResult().isSuccess()) {
                return writerMap.get("TAX");
            }
            
            switch (result.getDateCategory()) {
                case CURRENT:
                    return writerMap.get("CURRENT");
                case OLDER:
                    return writerMap.get("OLDER");
                case FUTURE:
                    return writerMap.get("FUTURE");
                default:
                    return writerMap.get("ERROR");
            }
        };
    }
    
    private FlatFileItemWriter<InvoiceProcessingService.ProcessingResult> errorWriter() {
        return new FlatFileItemWriterBuilder<InvoiceProcessingService.ProcessingResult>()
            .name("errorWriter")
            .resource(new FileSystemResource(errorFile))
            .lineAggregator(result -> CsvParser.formatErrorLine(
                result.getRecord().getRawLine(), 
                result.getErrorMessage()))
            .build();
    }
    
    private FlatFileItemWriter<InvoiceProcessingService.ProcessingResult> currentWriter() {
        return createInvoiceWriter("currentWriter", currentFile);
    }
    
    private FlatFileItemWriter<InvoiceProcessingService.ProcessingResult> olderWriter() {
        return createInvoiceWriter("olderWriter", olderFile);
    }
    
    private FlatFileItemWriter<InvoiceProcessingService.ProcessingResult> futureWriter() {
        return createInvoiceWriter("futureWriter", futureFile);
    }
    
    private FlatFileItemWriter<InvoiceProcessingService.ProcessingResult> taxWriter() {
        return new FlatFileItemWriterBuilder<InvoiceProcessingService.ProcessingResult>()
            .name("taxWriter")
            .resource(new FileSystemResource(taxFile))
            .lineAggregator(result -> {
                InvoiceRecord record = result.getRecord();
                return record.toCsvString() + "," + result.getTaxResult().getVatAmount().toString();
            })
            .build();
    }
    
    private FlatFileItemWriter<InvoiceProcessingService.ProcessingResult> createInvoiceWriter(
            String name, String file) {
        return new FlatFileItemWriterBuilder<InvoiceProcessingService.ProcessingResult>()
            .name(name)
            .resource(new FileSystemResource(file))
            .lineAggregator(result -> result.getRecord().toCsvString())
            .build();
    }
    
    private static class InvoiceCacheHolder {
        private static final ThreadLocal<Map<InvoiceKey, InvoiceSnapshot>> cache = new ThreadLocal<>();
        
        static void setCache(Map<InvoiceKey, InvoiceSnapshot> invoiceCache) {
            cache.set(invoiceCache);
        }
        
        static Map<InvoiceKey, InvoiceSnapshot> getCache() {
            return cache.get();
        }
        
        static void clear() {
            cache.remove();
        }
    }
    
    private static class InvoiceCacheLoader implements StepExecutionListener {
        private final InvoiceRepository invoiceRepository;
        
        InvoiceCacheLoader(InvoiceRepository invoiceRepository) {
            this.invoiceRepository = invoiceRepository;
        }
        
        @Override
        public void beforeStep(StepExecution stepExecution) {
            logger.info("Loading invoice cache before step execution");
            Map<InvoiceKey, InvoiceSnapshot> cache = invoiceRepository.loadAllInvoices();
            InvoiceCacheHolder.setCache(cache);
        }
        
        @Override
        public org.springframework.batch.core.ExitStatus afterStep(StepExecution stepExecution) {
            logger.info("Clearing invoice cache after step execution");
            InvoiceCacheHolder.clear();
            return stepExecution.getExitStatus();
        }
    }
}
