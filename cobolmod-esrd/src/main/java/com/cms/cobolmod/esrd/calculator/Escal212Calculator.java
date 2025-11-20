package com.cms.cobolmod.esrd.calculator;

import com.cms.cobolmod.esrd.domain.BillRecord;
import com.cms.cobolmod.esrd.domain.PpsData;
import com.cms.cobolmod.esrd.domain.WageRateRecord;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class Escal212Calculator extends BaseEsrdCalculator {
    private static final String VERSION = "C21.2";
    private static final BigDecimal DRUG_ADDON = new BigDecimal("1.0000");
    private static final BigDecimal NAT_LABOR_PCT = new BigDecimal("0.53711");
    private static final BigDecimal NAT_NONLABOR_PCT = new BigDecimal("0.46289");
    private static final BigDecimal CASE_MIX_BDGT_NEUT_FACTOR = new BigDecimal("1.0000");
    
    @Override
    public String getVersion() {
        return VERSION;
    }
    
    @Override
    public void calculate(BillRecord billRecord, PpsData ppsData, WageRateRecord wageRateRecord) {
        logger.info("Starting ESCAL212 calculation (2021.2 version with corrected network fee reduction)");
        
        ppsData.setReturnCode(0);
        ppsData.setCalculationVersionCode(VERSION);
        
        performInitialEdits(billRecord, ppsData);
        if (ppsData.getReturnCode() != 0) {
            logger.warn("Initial edits failed with return code: {}", ppsData.getReturnCode());
            return;
        }
        
        BigDecimal wageAdjustedRate;
        if ("40".equals(billRecord.getProviderType())) {
            wageAdjustedRate = wageRateRecord.getRate1();
        } else {
            wageAdjustedRate = wageRateRecord.getRate2();
        }
        
        if (billRecord.getSpecialWageIndex() != null && 
            billRecord.getSpecialWageIndex().compareTo(BigDecimal.ZERO) > 0) {
            wageAdjustedRate = billRecord.getSpecialWageIndex();
        }
        
        ppsData.setWageAdjustedRate(wageAdjustedRate);
        
        int age = calculateAge(billRecord.getThroughDate(), billRecord.getDateOfBirth());
        BigDecimal ageFactor = getAgeFactor(age);
        ppsData.setAgeFactor(ageFactor);
        
        BigDecimal bsa = calculateBsa(billRecord.getPatientHeight(), billRecord.getPatientWeight());
        BigDecimal bsaFactor = getBsaFactor(bsa);
        ppsData.setBsaFactor(bsaFactor);
        
        BigDecimal bmi = calculateBmi(billRecord.getPatientHeight(), billRecord.getPatientWeight());
        BigDecimal bmiFactor = getBmiFactor(bmi);
        ppsData.setBmiFactor(bmiFactor);
        
        BigDecimal caseMixAdjustedRate = wageAdjustedRate
            .multiply(ageFactor)
            .multiply(bsaFactor)
            .multiply(bmiFactor)
            .multiply(CASE_MIX_BDGT_NEUT_FACTOR)
            .setScale(2, ROUNDING);
        
        BigDecimal finalPayment = caseMixAdjustedRate
            .multiply(DRUG_ADDON)
            .setScale(2, ROUNDING);
        
        ppsData.setFinalPaymentAmount(finalPayment);
        ppsData.setBudgetNeutralityRate(CASE_MIX_BDGT_NEUT_FACTOR);
        ppsData.setNationalLaborPercent(NAT_LABOR_PCT);
        ppsData.setNationalNonLaborPercent(NAT_NONLABOR_PCT);
        
        logger.info("ESCAL212 calculation completed. Final payment: {}", finalPayment);
    }
}
