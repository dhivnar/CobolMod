package com.cms.cobolmod.esrd.domain;

import java.math.BigDecimal;

public class PpsData {
    private int returnCode;
    private String msa;
    private String cbsa;
    private BigDecimal wageAdjustedRate;
    private BigDecimal finalPaymentAmount;
    private String calculationVersionCode;
    private String conditionCode;
    private String revenueCode;
    private BigDecimal nationalLaborPercent;
    private BigDecimal nationalNonLaborPercent;
    private BigDecimal ageFactor;
    private BigDecimal bsaFactor;
    private BigDecimal bmiFactor;
    private BigDecimal budgetNeutralityRate;
    
    public PpsData() {
        this.returnCode = 0;
    }
    
    public int getReturnCode() {
        return returnCode;
    }
    
    public void setReturnCode(int returnCode) {
        this.returnCode = returnCode;
    }
    
    public String getMsa() {
        return msa;
    }
    
    public void setMsa(String msa) {
        this.msa = msa;
    }
    
    public String getCbsa() {
        return cbsa;
    }
    
    public void setCbsa(String cbsa) {
        this.cbsa = cbsa;
    }
    
    public BigDecimal getWageAdjustedRate() {
        return wageAdjustedRate;
    }
    
    public void setWageAdjustedRate(BigDecimal wageAdjustedRate) {
        this.wageAdjustedRate = wageAdjustedRate;
    }
    
    public BigDecimal getFinalPaymentAmount() {
        return finalPaymentAmount;
    }
    
    public void setFinalPaymentAmount(BigDecimal finalPaymentAmount) {
        this.finalPaymentAmount = finalPaymentAmount;
    }
    
    public String getCalculationVersionCode() {
        return calculationVersionCode;
    }
    
    public void setCalculationVersionCode(String calculationVersionCode) {
        this.calculationVersionCode = calculationVersionCode;
    }
    
    public BigDecimal getAgeFactor() {
        return ageFactor;
    }
    
    public void setAgeFactor(BigDecimal ageFactor) {
        this.ageFactor = ageFactor;
    }
    
    public BigDecimal getBsaFactor() {
        return bsaFactor;
    }
    
    public void setBsaFactor(BigDecimal bsaFactor) {
        this.bsaFactor = bsaFactor;
    }
    
    public BigDecimal getBmiFactor() {
        return bmiFactor;
    }
    
    public void setBmiFactor(BigDecimal bmiFactor) {
        this.bmiFactor = bmiFactor;
    }
    
    public BigDecimal getBudgetNeutralityRate() {
        return budgetNeutralityRate;
    }
    
    public void setBudgetNeutralityRate(BigDecimal budgetNeutralityRate) {
        this.budgetNeutralityRate = budgetNeutralityRate;
    }
    
    public BigDecimal getNationalLaborPercent() {
        return nationalLaborPercent;
    }
    
    public void setNationalLaborPercent(BigDecimal nationalLaborPercent) {
        this.nationalLaborPercent = nationalLaborPercent;
    }
    
    public BigDecimal getNationalNonLaborPercent() {
        return nationalNonLaborPercent;
    }
    
    public void setNationalNonLaborPercent(BigDecimal nationalNonLaborPercent) {
        this.nationalNonLaborPercent = nationalNonLaborPercent;
    }
    
    public String getConditionCode() {
        return conditionCode;
    }
    
    public void setConditionCode(String conditionCode) {
        this.conditionCode = conditionCode;
    }
    
    public String getRevenueCode() {
        return revenueCode;
    }
    
    public void setRevenueCode(String revenueCode) {
        this.revenueCode = revenueCode;
    }
}
