package com.invoice.processor.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@Slf4j
public class TemporalRoutingService {
    
    public enum DateCategory {
        CURRENT,
        OLDER,
        FUTURE
    }
    
    public DateCategory categorizeDate(LocalDate invoiceDate) {
        LocalDate today = LocalDate.now();
        
        if (invoiceDate.isEqual(today)) {
            return DateCategory.CURRENT;
        } else if (invoiceDate.isBefore(today)) {
            return DateCategory.OLDER;
        } else {
            return DateCategory.FUTURE;
        }
    }
}
