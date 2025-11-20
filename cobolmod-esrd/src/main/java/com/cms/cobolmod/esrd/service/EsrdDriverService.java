package com.cms.cobolmod.esrd.service;

import com.cms.cobolmod.esrd.calculator.EsrdCalculator;
import com.cms.cobolmod.esrd.domain.BillRecord;
import com.cms.cobolmod.esrd.domain.PpsData;
import com.cms.cobolmod.esrd.domain.WageRateRecord;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class EsrdDriverService {
    private static final Logger logger = LoggerFactory.getLogger(EsrdDriverService.class);
    private static final String DRIVER_VERSION = "D21.2";
    
    private final Map<String, EsrdCalculator> calculators;
    
    public EsrdDriverService(List<EsrdCalculator> calculatorList) {
        this.calculators = new HashMap<>();
        for (EsrdCalculator calculator : calculatorList) {
            calculators.put(calculator.getVersion(), calculator);
        }
        logger.info("Initialized ESRD Driver {} with {} calculators", 
            DRIVER_VERSION, calculators.size());
    }
    
    public PpsData processEsrdClaim(BillRecord billRecord, WageRateRecord wageRateRecord) {
        logger.info("Processing ESRD claim with driver version {}", DRIVER_VERSION);
        
        PpsData ppsData = new PpsData();
        
        String throughDate = billRecord.getThroughDate();
        if (throughDate == null || throughDate.length() < 8) {
            ppsData.setReturnCode(99);
            logger.error("Invalid through date");
            return ppsData;
        }
        
        int year = Integer.parseInt(throughDate.substring(0, 4));
        EsrdCalculator calculator = selectCalculator(year, throughDate);
        
        if (calculator == null) {
            ppsData.setReturnCode(98);
            logger.error("No calculator found for year {}", year);
            return ppsData;
        }
        
        logger.info("Selected calculator version: {}", calculator.getVersion());
        calculator.calculate(billRecord, ppsData, wageRateRecord);
        
        return ppsData;
    }
    
    private EsrdCalculator selectCalculator(int year, String throughDate) {
        if (year >= 2021) {
            int month = Integer.parseInt(throughDate.substring(4, 6));
            if (month >= 2) {
                return calculators.get("C21.2");
            }
            return calculators.get("C21.0");
        } else if (year == 2020) {
            return calculators.get("C20.0");
        } else if (year == 2019) {
            return calculators.get("C19.0");
        } else if (year == 2018) {
            return calculators.get("C18.0");
        } else if (year == 2017) {
            return calculators.get("C17.0");
        } else if (year == 2016) {
            return calculators.get("C16.0");
        } else if (year == 2015) {
            return calculators.get("C15.1");
        } else if (year == 2014) {
            return calculators.get("C14.0");
        } else if (year == 2013) {
            return calculators.get("C13.0");
        } else if (year == 2012) {
            return calculators.get("C12.2");
        } else if (year == 2011) {
            return calculators.get("C11.7");
        } else if (year == 2010) {
            return calculators.get("C10.0");
        } else if (year == 2009) {
            return calculators.get("C09.1");
        } else if (year == 2008) {
            return calculators.get("C08.0");
        } else if (year == 2007) {
            int month = Integer.parseInt(throughDate.substring(4, 6));
            if (month >= 4) {
                return calculators.get("C07.1");
            }
            return calculators.get("C07.0");
        } else if (year == 2006) {
            return calculators.get("C06.2");
        } else if (year == 2005) {
            return calculators.get("C05.6");
        }
        
        return null;
    }
    
    public String getDriverVersion() {
        return DRIVER_VERSION;
    }
}
