package com.esrd.model;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Represents bill information from the COBOL ESRD payment calculation system.
 * This class corresponds to the BILL-NEW-DATA structure in BILLCPY (ESRD_Cobol.txt lines 27-184).
 * 
 * Input data structure passed to the calculating subroutine from the driver subroutine.
 */
public class BillData {
    
    private String conditionCode;
    private String revenueCode;
    private BigDecimal patientHeight;
    private BigDecimal patientWeight;
    private LocalDate throughDate;
    private LocalDate dateOfBirth;
    
    private String npi;
    private String providerOscar;
    private String geoMsa;
    private String geoCbsa;
    private String specialPaymentIndicator;
    private String providerType;
    private BigDecimal specialWageIndex;
    private BigDecimal esrdRate;
    private String providerWaiveBlendPayIndicator;
    private String providerLowVolumeIndicator;
    private boolean pacificIslandTrustTerritory;
    private String qipReduction;
    private boolean supplementalWageIndexIndicator;
    private BigDecimal supplementalWageIndex;
    private String oldTestIndicator;
    
    private Integer claimNumDialysisSessions;
    private LocalDate lineItemDateOfService;
    private LocalDate dialysisStartDate;
    private BigDecimal totalPriceSubjectToOutlier;
    private BigDecimal payerOnlyValueCodeQ8;
    private String dataCode;
    private String payerOnlyValueCode;
    private BigDecimal payerOnlyValueCodeQGAmount;
    
    private String[] comorbidData;
    private String comorbidRecurrenceConditionCode;
    private String comorbidCwfReturnCode;
    
    private BigDecimal drugAddOnReturn;
    private BigDecimal msaWageAdjustment;
    private BigDecimal cbsaWageAdjustment;
    private BigDecimal cbsaWagePaymentRate;
    private Integer bloodDollar;
    private Integer ageReturn;
    private BigDecimal msaWageAmount;
    private BigDecimal cbsaWageIndex;
    private BigDecimal laborPercentage;
    private BigDecimal ppsBmi;
    private BigDecimal ppsBsa;
    private BigDecimal msaPercentage;
    private BigDecimal cbsaPercentage;
    private BigDecimal compositeBlendPercentage;
    private BigDecimal bundledBlendPercentage;
    private BigDecimal caseMixFactorAdjustedRate;
    
    private BigDecimal bundledBsa;
    private BigDecimal bundledBmi;
    private BigDecimal bundledOnsetFactor;
    private BigDecimal bundledComorbidMultiplier;
    private BigDecimal bundledWageAdjustedTrainingAmount;
    private BigDecimal bundledLowVolumeMultiplier;
    
    private BigDecimal outlierAgeFactor;
    private BigDecimal outlierBsa;
    private BigDecimal outlierBsaFactor;
    private BigDecimal outlierBmi;
    private BigDecimal outlierBmiFactor;
    private BigDecimal outlierOnsetFactor;
    private BigDecimal outlierComorbidMultiplier;
    private BigDecimal outlierLowVolumeMultiplier;
    private BigDecimal outlierAdjustedAverageMapAmount;
    private BigDecimal outlierLossSharingPercentage;
    private BigDecimal outlierImputedMap;
    private BigDecimal outlierFixedDollarLoss;
    private BigDecimal outlierPredictedMap;
    private BigDecimal outlierPredictedServicesMap;
    
    private String bundledTestIndicator;
    
    public BillData() {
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
    
    public LocalDate getThroughDate() {
        return throughDate;
    }
    
    public void setThroughDate(LocalDate throughDate) {
        this.throughDate = throughDate;
    }
    
    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }
    
    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }
    
    public String getNpi() {
        return npi;
    }
    
    public void setNpi(String npi) {
        this.npi = npi;
    }
    
    public String getProviderOscar() {
        return providerOscar;
    }
    
    public void setProviderOscar(String providerOscar) {
        this.providerOscar = providerOscar;
    }
    
    public String getGeoMsa() {
        return geoMsa;
    }
    
    public void setGeoMsa(String geoMsa) {
        this.geoMsa = geoMsa;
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
    
    public String getProviderType() {
        return providerType;
    }
    
    public void setProviderType(String providerType) {
        this.providerType = providerType;
    }
    
    public BigDecimal getSpecialWageIndex() {
        return specialWageIndex;
    }
    
    public void setSpecialWageIndex(BigDecimal specialWageIndex) {
        this.specialWageIndex = specialWageIndex;
    }
    
    public BigDecimal getEsrdRate() {
        return esrdRate;
    }
    
    public void setEsrdRate(BigDecimal esrdRate) {
        this.esrdRate = esrdRate;
    }
    
    public String getProviderWaiveBlendPayIndicator() {
        return providerWaiveBlendPayIndicator;
    }
    
    public void setProviderWaiveBlendPayIndicator(String providerWaiveBlendPayIndicator) {
        this.providerWaiveBlendPayIndicator = providerWaiveBlendPayIndicator;
    }
    
    public String getProviderLowVolumeIndicator() {
        return providerLowVolumeIndicator;
    }
    
    public void setProviderLowVolumeIndicator(String providerLowVolumeIndicator) {
        this.providerLowVolumeIndicator = providerLowVolumeIndicator;
    }
    
    public boolean isPacificIslandTrustTerritory() {
        return pacificIslandTrustTerritory;
    }
    
    public void setPacificIslandTrustTerritory(boolean pacificIslandTrustTerritory) {
        this.pacificIslandTrustTerritory = pacificIslandTrustTerritory;
    }
    
    public String getQipReduction() {
        return qipReduction;
    }
    
    public void setQipReduction(String qipReduction) {
        this.qipReduction = qipReduction;
    }
    
    public boolean isSupplementalWageIndexIndicator() {
        return supplementalWageIndexIndicator;
    }
    
    public void setSupplementalWageIndexIndicator(boolean supplementalWageIndexIndicator) {
        this.supplementalWageIndexIndicator = supplementalWageIndexIndicator;
    }
    
    public BigDecimal getSupplementalWageIndex() {
        return supplementalWageIndex;
    }
    
    public void setSupplementalWageIndex(BigDecimal supplementalWageIndex) {
        this.supplementalWageIndex = supplementalWageIndex;
    }
    
    public String getOldTestIndicator() {
        return oldTestIndicator;
    }
    
    public void setOldTestIndicator(String oldTestIndicator) {
        this.oldTestIndicator = oldTestIndicator;
    }
    
    public Integer getClaimNumDialysisSessions() {
        return claimNumDialysisSessions;
    }
    
    public void setClaimNumDialysisSessions(Integer claimNumDialysisSessions) {
        this.claimNumDialysisSessions = claimNumDialysisSessions;
    }
    
    public LocalDate getLineItemDateOfService() {
        return lineItemDateOfService;
    }
    
    public void setLineItemDateOfService(LocalDate lineItemDateOfService) {
        this.lineItemDateOfService = lineItemDateOfService;
    }
    
    public LocalDate getDialysisStartDate() {
        return dialysisStartDate;
    }
    
    public void setDialysisStartDate(LocalDate dialysisStartDate) {
        this.dialysisStartDate = dialysisStartDate;
    }
    
    public BigDecimal getTotalPriceSubjectToOutlier() {
        return totalPriceSubjectToOutlier;
    }
    
    public void setTotalPriceSubjectToOutlier(BigDecimal totalPriceSubjectToOutlier) {
        this.totalPriceSubjectToOutlier = totalPriceSubjectToOutlier;
    }
    
    public BigDecimal getPayerOnlyValueCodeQ8() {
        return payerOnlyValueCodeQ8;
    }
    
    public void setPayerOnlyValueCodeQ8(BigDecimal payerOnlyValueCodeQ8) {
        this.payerOnlyValueCodeQ8 = payerOnlyValueCodeQ8;
    }
    
    public String getDataCode() {
        return dataCode;
    }
    
    public void setDataCode(String dataCode) {
        this.dataCode = dataCode;
    }
    
    public String getPayerOnlyValueCode() {
        return payerOnlyValueCode;
    }
    
    public void setPayerOnlyValueCode(String payerOnlyValueCode) {
        this.payerOnlyValueCode = payerOnlyValueCode;
    }
    
    public BigDecimal getPayerOnlyValueCodeQGAmount() {
        return payerOnlyValueCodeQGAmount;
    }
    
    public void setPayerOnlyValueCodeQGAmount(BigDecimal payerOnlyValueCodeQGAmount) {
        this.payerOnlyValueCodeQGAmount = payerOnlyValueCodeQGAmount;
    }
    
    public String[] getComorbidData() {
        return comorbidData;
    }
    
    public void setComorbidData(String[] comorbidData) {
        this.comorbidData = comorbidData;
    }
    
    public String getComorbidRecurrenceConditionCode() {
        return comorbidRecurrenceConditionCode;
    }
    
    public void setComorbidRecurrenceConditionCode(String comorbidRecurrenceConditionCode) {
        this.comorbidRecurrenceConditionCode = comorbidRecurrenceConditionCode;
    }
    
    public String getComorbidCwfReturnCode() {
        return comorbidCwfReturnCode;
    }
    
    public void setComorbidCwfReturnCode(String comorbidCwfReturnCode) {
        this.comorbidCwfReturnCode = comorbidCwfReturnCode;
    }
    
    public BigDecimal getDrugAddOnReturn() {
        return drugAddOnReturn;
    }
    
    public void setDrugAddOnReturn(BigDecimal drugAddOnReturn) {
        this.drugAddOnReturn = drugAddOnReturn;
    }
    
    public BigDecimal getMsaWageAdjustment() {
        return msaWageAdjustment;
    }
    
    public void setMsaWageAdjustment(BigDecimal msaWageAdjustment) {
        this.msaWageAdjustment = msaWageAdjustment;
    }
    
    public BigDecimal getCbsaWageAdjustment() {
        return cbsaWageAdjustment;
    }
    
    public void setCbsaWageAdjustment(BigDecimal cbsaWageAdjustment) {
        this.cbsaWageAdjustment = cbsaWageAdjustment;
    }
    
    public BigDecimal getCbsaWagePaymentRate() {
        return cbsaWagePaymentRate;
    }
    
    public void setCbsaWagePaymentRate(BigDecimal cbsaWagePaymentRate) {
        this.cbsaWagePaymentRate = cbsaWagePaymentRate;
    }
    
    public Integer getBloodDollar() {
        return bloodDollar;
    }
    
    public void setBloodDollar(Integer bloodDollar) {
        this.bloodDollar = bloodDollar;
    }
    
    public Integer getAgeReturn() {
        return ageReturn;
    }
    
    public void setAgeReturn(Integer ageReturn) {
        this.ageReturn = ageReturn;
    }
    
    public BigDecimal getMsaWageAmount() {
        return msaWageAmount;
    }
    
    public void setMsaWageAmount(BigDecimal msaWageAmount) {
        this.msaWageAmount = msaWageAmount;
    }
    
    public BigDecimal getCbsaWageIndex() {
        return cbsaWageIndex;
    }
    
    public void setCbsaWageIndex(BigDecimal cbsaWageIndex) {
        this.cbsaWageIndex = cbsaWageIndex;
    }
    
    public BigDecimal getLaborPercentage() {
        return laborPercentage;
    }
    
    public void setLaborPercentage(BigDecimal laborPercentage) {
        this.laborPercentage = laborPercentage;
    }
    
    public BigDecimal getPpsBmi() {
        return ppsBmi;
    }
    
    public void setPpsBmi(BigDecimal ppsBmi) {
        this.ppsBmi = ppsBmi;
    }
    
    public BigDecimal getPpsBsa() {
        return ppsBsa;
    }
    
    public void setPpsBsa(BigDecimal ppsBsa) {
        this.ppsBsa = ppsBsa;
    }
    
    public BigDecimal getMsaPercentage() {
        return msaPercentage;
    }
    
    public void setMsaPercentage(BigDecimal msaPercentage) {
        this.msaPercentage = msaPercentage;
    }
    
    public BigDecimal getCbsaPercentage() {
        return cbsaPercentage;
    }
    
    public void setCbsaPercentage(BigDecimal cbsaPercentage) {
        this.cbsaPercentage = cbsaPercentage;
    }
    
    public BigDecimal getCompositeBlendPercentage() {
        return compositeBlendPercentage;
    }
    
    public void setCompositeBlendPercentage(BigDecimal compositeBlendPercentage) {
        this.compositeBlendPercentage = compositeBlendPercentage;
    }
    
    public BigDecimal getBundledBlendPercentage() {
        return bundledBlendPercentage;
    }
    
    public void setBundledBlendPercentage(BigDecimal bundledBlendPercentage) {
        this.bundledBlendPercentage = bundledBlendPercentage;
    }
    
    public BigDecimal getCaseMixFactorAdjustedRate() {
        return caseMixFactorAdjustedRate;
    }
    
    public void setCaseMixFactorAdjustedRate(BigDecimal caseMixFactorAdjustedRate) {
        this.caseMixFactorAdjustedRate = caseMixFactorAdjustedRate;
    }
    
    public BigDecimal getBundledBsa() {
        return bundledBsa;
    }
    
    public void setBundledBsa(BigDecimal bundledBsa) {
        this.bundledBsa = bundledBsa;
    }
    
    public BigDecimal getBundledBmi() {
        return bundledBmi;
    }
    
    public void setBundledBmi(BigDecimal bundledBmi) {
        this.bundledBmi = bundledBmi;
    }
    
    public BigDecimal getBundledOnsetFactor() {
        return bundledOnsetFactor;
    }
    
    public void setBundledOnsetFactor(BigDecimal bundledOnsetFactor) {
        this.bundledOnsetFactor = bundledOnsetFactor;
    }
    
    public BigDecimal getBundledComorbidMultiplier() {
        return bundledComorbidMultiplier;
    }
    
    public void setBundledComorbidMultiplier(BigDecimal bundledComorbidMultiplier) {
        this.bundledComorbidMultiplier = bundledComorbidMultiplier;
    }
    
    public BigDecimal getBundledWageAdjustedTrainingAmount() {
        return bundledWageAdjustedTrainingAmount;
    }
    
    public void setBundledWageAdjustedTrainingAmount(BigDecimal bundledWageAdjustedTrainingAmount) {
        this.bundledWageAdjustedTrainingAmount = bundledWageAdjustedTrainingAmount;
    }
    
    public BigDecimal getBundledLowVolumeMultiplier() {
        return bundledLowVolumeMultiplier;
    }
    
    public void setBundledLowVolumeMultiplier(BigDecimal bundledLowVolumeMultiplier) {
        this.bundledLowVolumeMultiplier = bundledLowVolumeMultiplier;
    }
    
    public BigDecimal getOutlierAgeFactor() {
        return outlierAgeFactor;
    }
    
    public void setOutlierAgeFactor(BigDecimal outlierAgeFactor) {
        this.outlierAgeFactor = outlierAgeFactor;
    }
    
    public BigDecimal getOutlierBsa() {
        return outlierBsa;
    }
    
    public void setOutlierBsa(BigDecimal outlierBsa) {
        this.outlierBsa = outlierBsa;
    }
    
    public BigDecimal getOutlierBsaFactor() {
        return outlierBsaFactor;
    }
    
    public void setOutlierBsaFactor(BigDecimal outlierBsaFactor) {
        this.outlierBsaFactor = outlierBsaFactor;
    }
    
    public BigDecimal getOutlierBmi() {
        return outlierBmi;
    }
    
    public void setOutlierBmi(BigDecimal outlierBmi) {
        this.outlierBmi = outlierBmi;
    }
    
    public BigDecimal getOutlierBmiFactor() {
        return outlierBmiFactor;
    }
    
    public void setOutlierBmiFactor(BigDecimal outlierBmiFactor) {
        this.outlierBmiFactor = outlierBmiFactor;
    }
    
    public BigDecimal getOutlierOnsetFactor() {
        return outlierOnsetFactor;
    }
    
    public void setOutlierOnsetFactor(BigDecimal outlierOnsetFactor) {
        this.outlierOnsetFactor = outlierOnsetFactor;
    }
    
    public BigDecimal getOutlierComorbidMultiplier() {
        return outlierComorbidMultiplier;
    }
    
    public void setOutlierComorbidMultiplier(BigDecimal outlierComorbidMultiplier) {
        this.outlierComorbidMultiplier = outlierComorbidMultiplier;
    }
    
    public BigDecimal getOutlierLowVolumeMultiplier() {
        return outlierLowVolumeMultiplier;
    }
    
    public void setOutlierLowVolumeMultiplier(BigDecimal outlierLowVolumeMultiplier) {
        this.outlierLowVolumeMultiplier = outlierLowVolumeMultiplier;
    }
    
    public BigDecimal getOutlierAdjustedAverageMapAmount() {
        return outlierAdjustedAverageMapAmount;
    }
    
    public void setOutlierAdjustedAverageMapAmount(BigDecimal outlierAdjustedAverageMapAmount) {
        this.outlierAdjustedAverageMapAmount = outlierAdjustedAverageMapAmount;
    }
    
    public BigDecimal getOutlierLossSharingPercentage() {
        return outlierLossSharingPercentage;
    }
    
    public void setOutlierLossSharingPercentage(BigDecimal outlierLossSharingPercentage) {
        this.outlierLossSharingPercentage = outlierLossSharingPercentage;
    }
    
    public BigDecimal getOutlierImputedMap() {
        return outlierImputedMap;
    }
    
    public void setOutlierImputedMap(BigDecimal outlierImputedMap) {
        this.outlierImputedMap = outlierImputedMap;
    }
    
    public BigDecimal getOutlierFixedDollarLoss() {
        return outlierFixedDollarLoss;
    }
    
    public void setOutlierFixedDollarLoss(BigDecimal outlierFixedDollarLoss) {
        this.outlierFixedDollarLoss = outlierFixedDollarLoss;
    }
    
    public BigDecimal getOutlierPredictedMap() {
        return outlierPredictedMap;
    }
    
    public void setOutlierPredictedMap(BigDecimal outlierPredictedMap) {
        this.outlierPredictedMap = outlierPredictedMap;
    }
    
    public BigDecimal getOutlierPredictedServicesMap() {
        return outlierPredictedServicesMap;
    }
    
    public void setOutlierPredictedServicesMap(BigDecimal outlierPredictedServicesMap) {
        this.outlierPredictedServicesMap = outlierPredictedServicesMap;
    }
    
    public String getBundledTestIndicator() {
        return bundledTestIndicator;
    }
    
    public void setBundledTestIndicator(String bundledTestIndicator) {
        this.bundledTestIndicator = bundledTestIndicator;
    }
}
