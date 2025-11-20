package com.cms.cobolmod.esrd.calculator;

import com.cms.cobolmod.esrd.domain.BillRecord;
import com.cms.cobolmod.esrd.domain.PpsData;
import com.cms.cobolmod.esrd.domain.WageRateRecord;

import java.math.BigDecimal;

public class GenericEsrdCalculator extends BaseEsrdCalculator {
    private static final BigDecimal NAT_LABOR_PCT = new BigDecimal("0.53711");
    private static final BigDecimal NAT_NONLABOR_PCT = new BigDecimal("0.46289");
    
    private final String version;
    private final BigDecimal drugAddon;
    private final BigDecimal caseMixBdgtNeutFactor;
    
    public GenericEsrdCalculator(String version, BigDecimal drugAddon, BigDecimal caseMixBdgtNeutFactor) {
        this.version = version;
        this.drugAddon = drugAddon;
        this.caseMixBdgtNeutFactor = caseMixBdgtNeutFactor;
    }
    
    @Override
    public String getVersion() {
        return version;
    }
    
    @Override
    public void calculate(BillRecord billRecord, PpsData ppsData, WageRateRecord wageRateRecord) {
        logger.info("Starting {} calculation", version);
        
        ppsData.setReturnCode(0);
        ppsData.setCalculationVersionCode(version);
        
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
            .multiply(caseMixBdgtNeutFactor)
            .setScale(2, ROUNDING);
        
        BigDecimal finalPayment = caseMixAdjustedRate
            .multiply(drugAddon)
            .setScale(2, ROUNDING);
        
        ppsData.setFinalPaymentAmount(finalPayment);
        ppsData.setBudgetNeutralityRate(caseMixBdgtNeutFactor);
        ppsData.setNationalLaborPercent(NAT_LABOR_PCT);
        ppsData.setNationalNonLaborPercent(NAT_NONLABOR_PCT);
        
        logger.info("{} calculation completed. Final payment: {}", version, finalPayment);
    }
}
