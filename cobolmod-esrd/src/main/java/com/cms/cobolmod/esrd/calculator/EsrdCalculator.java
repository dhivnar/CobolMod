package com.cms.cobolmod.esrd.calculator;

import com.cms.cobolmod.esrd.domain.BillRecord;
import com.cms.cobolmod.esrd.domain.PpsData;
import com.cms.cobolmod.esrd.domain.WageRateRecord;

public interface EsrdCalculator {
    String getVersion();
    
    void calculate(BillRecord billRecord, PpsData ppsData, WageRateRecord wageRateRecord);
}
