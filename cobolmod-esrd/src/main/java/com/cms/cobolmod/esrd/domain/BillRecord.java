package com.cms.cobolmod.esrd.domain;

import java.math.BigDecimal;

public class BillRecord {
    private String conditionCode;
    private String revenueCode;
    private BigDecimal patientHeight;
    private BigDecimal patientWeight;
    private String throughDate;
    private String dateOfBirth;
    private String providerNpi;
    private String providerOscar;
    private String geoMsa;
    private String geoCbsa;
    private String specialPaymentIndicator;
    private String providerType;
    private BigDecimal specialWageIndex;
    private BigDecimal esrdRate;
    private String providerWaiveBlendPayIndicator;
    private String providerLowVolumeIndicator;
    private String pacificIsTrustTerritory;
    private String qipReduction;
    private String supplementalWageIndexIndicator;
    private BigDecimal supplementalWageIndex;
    private int claimNumDialysisSessions;
    private String lineItemDateOfService;
    private String dialysisStartDate;
    private BigDecimal totalPriceSubOutlier;
    private BigDecimal payerOnlyVcQ8;
    private String dataCode;
    private String payerOnlyValueCode;
    private BigDecimal payerOnlyVcQgAmount;
    private String[] comorbidData;
    private String comorbidRecurrenceConditionCode;
    private String comorbidCwfReturnCode;
    private String bundledTestIndicator;
    
    public BillRecord() {
        this.comorbidData = new String[6];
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
    
    public BigDecimal getPatientHeight() {
        return patientHeight;
    }
    
    public void setPatientHeight(BigDecimal patientHeight) {
        this.patientHeight = patientHeight;
    }
    
    public BigDecimal getPatientWeight() {
        return patientWeight;
    }
    
    public void setPatientWeight(BigDecimal patientWeight) {
        this.patientWeight = patientWeight;
    }
    
    public String getThroughDate() {
        return throughDate;
    }
    
    public void setThroughDate(String throughDate) {
        this.throughDate = throughDate;
    }
    
    public String getDateOfBirth() {
        return dateOfBirth;
    }
    
    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }
    
    public String getProviderType() {
        return providerType;
    }
    
    public void setProviderType(String providerType) {
        this.providerType = providerType;
    }
    
    public String getGeoCbsa() {
        return geoCbsa;
    }
    
    public void setGeoCbsa(String geoCbsa) {
        this.geoCbsa = geoCbsa;
    }
    
    public String getSpecialPaymentIndicator() {
        return specialPaymentIndicator;
    }
    
    public void setSpecialPaymentIndicator(String specialPaymentIndicator) {
        this.specialPaymentIndicator = specialPaymentIndicator;
    }
    
    public BigDecimal getSpecialWageIndex() {
        return specialWageIndex;
    }
    
    public void setSpecialWageIndex(BigDecimal specialWageIndex) {
        this.specialWageIndex = specialWageIndex;
    }
    
    public String[] getComorbidData() {
        return comorbidData;
    }
    
    public void setComorbidData(String[] comorbidData) {
        this.comorbidData = comorbidData;
    }
    
    public String getBundledTestIndicator() {
        return bundledTestIndicator;
    }
    
    public void setBundledTestIndicator(String bundledTestIndicator) {
        this.bundledTestIndicator = bundledTestIndicator;
    }
}
