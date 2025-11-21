package com.esrd.model;

import java.math.BigDecimal;

/**
 * Represents PPS (Prospective Payment System) data from the COBOL ESRD payment calculation system.
 * This class corresponds to the PPS-DATA-ALL structure in BILLCPY (ESRD_Cobol.txt lines 190-265).
 * 
 * Output data structure returned from the calculating subroutine to the driver program.
 */
public class PPSData {
    
    private Integer returnCode;
    
    private String msa;
    private String cbsa;
    private BigDecimal wageAdjustedRate;
    private BigDecimal finalPaymentAmount;
    private String calculationVersionCode;
    private String conditionCode;
    private String revenueCode;
    private BigDecimal wage2011AdjustedRate;
    private BigDecimal national2011LaborPercentage;
    private BigDecimal national2011NonLaborPercentage;
    
    private BigDecimal nationalLaborPercentage;
    private BigDecimal nationalNonLaborPercentage;
    private BigDecimal ageFactor;
    private BigDecimal bsaFactor;
    private BigDecimal bmiFactor;
    private BigDecimal budgetNeutralityRate;
    private BigDecimal ageFactor2011;
    private BigDecimal bsaFactor2011;
    private BigDecimal bmiFactor2011;
    private BigDecimal budgetNeutralityRate2011;
    
    private String comorbidMa2011;
    private String comorbidMaCc2011;
    private String comorbidPay2011;
    private BigDecimal fullCompositeRate2011;
    private BigDecimal blendCompositeRate2011;
    private BigDecimal fullPpsRate2011;
    private BigDecimal blendPpsRate2011;
    private BigDecimal fullOutlierRate2011;
    private BigDecimal blendOutlierRate2011;
    
    private BigDecimal msaAdjustedYearAmount;
    private BigDecimal lowVolumeAmount;
    private BigDecimal outlierCaseMixPredictedMap;
    private BigDecimal outlierHemoEquivalentDialysisSessions;
    private BigDecimal outlierSubjectBsa;
    private BigDecimal outlierSubjectBmi;
    private BigDecimal drugAdjustment49Cent;
    private BigDecimal caseMixBsa;
    private BigDecimal caseMixBmiLessThan18_5;
    private BigDecimal bundledBasePaymentRate;
    private BigDecimal bundledAdjustedBaseWageAmount;
    private BigDecimal compositeRateBsaMultiplier;
    private BigDecimal compositeRateBmiMultiplier;
    private BigDecimal bundledCbsaWageIndex;
    private BigDecimal bundledWageAdjustedTrainingAmount;
    private BigDecimal trainingAddOnPaymentAmount;
    private BigDecimal outlierNonPerDiemPayment;
    private BigDecimal compositePaymentRate;
    private BigDecimal tdapaReturn;
    private BigDecimal tpniesReturn;
    private BigDecimal networkReductionReturn;
    private BigDecimal adjustedBaseWageBeforeEtcHdpa;
    
    public PPSData() {
    }
    
    
    public Integer getReturnCode() {
        return returnCode;
    }
    
    public void setReturnCode(Integer returnCode) {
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
    
    public BigDecimal getWage2011AdjustedRate() {
        return wage2011AdjustedRate;
    }
    
    public void setWage2011AdjustedRate(BigDecimal wage2011AdjustedRate) {
        this.wage2011AdjustedRate = wage2011AdjustedRate;
    }
    
    public BigDecimal getNational2011LaborPercentage() {
        return national2011LaborPercentage;
    }
    
    public void setNational2011LaborPercentage(BigDecimal national2011LaborPercentage) {
        this.national2011LaborPercentage = national2011LaborPercentage;
    }
    
    public BigDecimal getNational2011NonLaborPercentage() {
        return national2011NonLaborPercentage;
    }
    
    public void setNational2011NonLaborPercentage(BigDecimal national2011NonLaborPercentage) {
        this.national2011NonLaborPercentage = national2011NonLaborPercentage;
    }
    
    public BigDecimal getNationalLaborPercentage() {
        return nationalLaborPercentage;
    }
    
    public void setNationalLaborPercentage(BigDecimal nationalLaborPercentage) {
        this.nationalLaborPercentage = nationalLaborPercentage;
    }
    
    public BigDecimal getNationalNonLaborPercentage() {
        return nationalNonLaborPercentage;
    }
    
    public void setNationalNonLaborPercentage(BigDecimal nationalNonLaborPercentage) {
        this.nationalNonLaborPercentage = nationalNonLaborPercentage;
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
    
    public BigDecimal getAgeFactor2011() {
        return ageFactor2011;
    }
    
    public void setAgeFactor2011(BigDecimal ageFactor2011) {
        this.ageFactor2011 = ageFactor2011;
    }
    
    public BigDecimal getBsaFactor2011() {
        return bsaFactor2011;
    }
    
    public void setBsaFactor2011(BigDecimal bsaFactor2011) {
        this.bsaFactor2011 = bsaFactor2011;
    }
    
    public BigDecimal getBmiFactor2011() {
        return bmiFactor2011;
    }
    
    public void setBmiFactor2011(BigDecimal bmiFactor2011) {
        this.bmiFactor2011 = bmiFactor2011;
    }
    
    public BigDecimal getBudgetNeutralityRate2011() {
        return budgetNeutralityRate2011;
    }
    
    public void setBudgetNeutralityRate2011(BigDecimal budgetNeutralityRate2011) {
        this.budgetNeutralityRate2011 = budgetNeutralityRate2011;
    }
    
    public String getComorbidMa2011() {
        return comorbidMa2011;
    }
    
    public void setComorbidMa2011(String comorbidMa2011) {
        this.comorbidMa2011 = comorbidMa2011;
    }
    
    public String getComorbidMaCc2011() {
        return comorbidMaCc2011;
    }
    
    public void setComorbidMaCc2011(String comorbidMaCc2011) {
        this.comorbidMaCc2011 = comorbidMaCc2011;
    }
    
    public String getComorbidPay2011() {
        return comorbidPay2011;
    }
    
    public void setComorbidPay2011(String comorbidPay2011) {
        this.comorbidPay2011 = comorbidPay2011;
    }
    
    public BigDecimal getFullCompositeRate2011() {
        return fullCompositeRate2011;
    }
    
    public void setFullCompositeRate2011(BigDecimal fullCompositeRate2011) {
        this.fullCompositeRate2011 = fullCompositeRate2011;
    }
    
    public BigDecimal getBlendCompositeRate2011() {
        return blendCompositeRate2011;
    }
    
    public void setBlendCompositeRate2011(BigDecimal blendCompositeRate2011) {
        this.blendCompositeRate2011 = blendCompositeRate2011;
    }
    
    public BigDecimal getFullPpsRate2011() {
        return fullPpsRate2011;
    }
    
    public void setFullPpsRate2011(BigDecimal fullPpsRate2011) {
        this.fullPpsRate2011 = fullPpsRate2011;
    }
    
    public BigDecimal getBlendPpsRate2011() {
        return blendPpsRate2011;
    }
    
    public void setBlendPpsRate2011(BigDecimal blendPpsRate2011) {
        this.blendPpsRate2011 = blendPpsRate2011;
    }
    
    public BigDecimal getFullOutlierRate2011() {
        return fullOutlierRate2011;
    }
    
    public void setFullOutlierRate2011(BigDecimal fullOutlierRate2011) {
        this.fullOutlierRate2011 = fullOutlierRate2011;
    }
    
    public BigDecimal getBlendOutlierRate2011() {
        return blendOutlierRate2011;
    }
    
    public void setBlendOutlierRate2011(BigDecimal blendOutlierRate2011) {
        this.blendOutlierRate2011 = blendOutlierRate2011;
    }
    
    public BigDecimal getMsaAdjustedYearAmount() {
        return msaAdjustedYearAmount;
    }
    
    public void setMsaAdjustedYearAmount(BigDecimal msaAdjustedYearAmount) {
        this.msaAdjustedYearAmount = msaAdjustedYearAmount;
    }
    
    public BigDecimal getLowVolumeAmount() {
        return lowVolumeAmount;
    }
    
    public void setLowVolumeAmount(BigDecimal lowVolumeAmount) {
        this.lowVolumeAmount = lowVolumeAmount;
    }
    
    public BigDecimal getOutlierCaseMixPredictedMap() {
        return outlierCaseMixPredictedMap;
    }
    
    public void setOutlierCaseMixPredictedMap(BigDecimal outlierCaseMixPredictedMap) {
        this.outlierCaseMixPredictedMap = outlierCaseMixPredictedMap;
    }
    
    public BigDecimal getOutlierHemoEquivalentDialysisSessions() {
        return outlierHemoEquivalentDialysisSessions;
    }
    
    public void setOutlierHemoEquivalentDialysisSessions(BigDecimal outlierHemoEquivalentDialysisSessions) {
        this.outlierHemoEquivalentDialysisSessions = outlierHemoEquivalentDialysisSessions;
    }
    
    public BigDecimal getOutlierSubjectBsa() {
        return outlierSubjectBsa;
    }
    
    public void setOutlierSubjectBsa(BigDecimal outlierSubjectBsa) {
        this.outlierSubjectBsa = outlierSubjectBsa;
    }
    
    public BigDecimal getOutlierSubjectBmi() {
        return outlierSubjectBmi;
    }
    
    public void setOutlierSubjectBmi(BigDecimal outlierSubjectBmi) {
        this.outlierSubjectBmi = outlierSubjectBmi;
    }
    
    public BigDecimal getDrugAdjustment49Cent() {
        return drugAdjustment49Cent;
    }
    
    public void setDrugAdjustment49Cent(BigDecimal drugAdjustment49Cent) {
        this.drugAdjustment49Cent = drugAdjustment49Cent;
    }
    
    public BigDecimal getCaseMixBsa() {
        return caseMixBsa;
    }
    
    public void setCaseMixBsa(BigDecimal caseMixBsa) {
        this.caseMixBsa = caseMixBsa;
    }
    
    public BigDecimal getCaseMixBmiLessThan18_5() {
        return caseMixBmiLessThan18_5;
    }
    
    public void setCaseMixBmiLessThan18_5(BigDecimal caseMixBmiLessThan18_5) {
        this.caseMixBmiLessThan18_5 = caseMixBmiLessThan18_5;
    }
    
    public BigDecimal getBundledBasePaymentRate() {
        return bundledBasePaymentRate;
    }
    
    public void setBundledBasePaymentRate(BigDecimal bundledBasePaymentRate) {
        this.bundledBasePaymentRate = bundledBasePaymentRate;
    }
    
    public BigDecimal getBundledAdjustedBaseWageAmount() {
        return bundledAdjustedBaseWageAmount;
    }
    
    public void setBundledAdjustedBaseWageAmount(BigDecimal bundledAdjustedBaseWageAmount) {
        this.bundledAdjustedBaseWageAmount = bundledAdjustedBaseWageAmount;
    }
    
    public BigDecimal getCompositeRateBsaMultiplier() {
        return compositeRateBsaMultiplier;
    }
    
    public void setCompositeRateBsaMultiplier(BigDecimal compositeRateBsaMultiplier) {
        this.compositeRateBsaMultiplier = compositeRateBsaMultiplier;
    }
    
    public BigDecimal getCompositeRateBmiMultiplier() {
        return compositeRateBmiMultiplier;
    }
    
    public void setCompositeRateBmiMultiplier(BigDecimal compositeRateBmiMultiplier) {
        this.compositeRateBmiMultiplier = compositeRateBmiMultiplier;
    }
    
    public BigDecimal getBundledCbsaWageIndex() {
        return bundledCbsaWageIndex;
    }
    
    public void setBundledCbsaWageIndex(BigDecimal bundledCbsaWageIndex) {
        this.bundledCbsaWageIndex = bundledCbsaWageIndex;
    }
    
    public BigDecimal getBundledWageAdjustedTrainingAmount() {
        return bundledWageAdjustedTrainingAmount;
    }
    
    public void setBundledWageAdjustedTrainingAmount(BigDecimal bundledWageAdjustedTrainingAmount) {
        this.bundledWageAdjustedTrainingAmount = bundledWageAdjustedTrainingAmount;
    }
    
    public BigDecimal getTrainingAddOnPaymentAmount() {
        return trainingAddOnPaymentAmount;
    }
    
    public void setTrainingAddOnPaymentAmount(BigDecimal trainingAddOnPaymentAmount) {
        this.trainingAddOnPaymentAmount = trainingAddOnPaymentAmount;
    }
    
    public BigDecimal getOutlierNonPerDiemPayment() {
        return outlierNonPerDiemPayment;
    }
    
    public void setOutlierNonPerDiemPayment(BigDecimal outlierNonPerDiemPayment) {
        this.outlierNonPerDiemPayment = outlierNonPerDiemPayment;
    }
    
    public BigDecimal getCompositePaymentRate() {
        return compositePaymentRate;
    }
    
    public void setCompositePaymentRate(BigDecimal compositePaymentRate) {
        this.compositePaymentRate = compositePaymentRate;
    }
    
    public BigDecimal getTdapaReturn() {
        return tdapaReturn;
    }
    
    public void setTdapaReturn(BigDecimal tdapaReturn) {
        this.tdapaReturn = tdapaReturn;
    }
    
    public BigDecimal getTpniesReturn() {
        return tpniesReturn;
    }
    
    public void setTpniesReturn(BigDecimal tpniesReturn) {
        this.tpniesReturn = tpniesReturn;
    }
    
    public BigDecimal getNetworkReductionReturn() {
        return networkReductionReturn;
    }
    
    public void setNetworkReductionReturn(BigDecimal networkReductionReturn) {
        this.networkReductionReturn = networkReductionReturn;
    }
    
    public BigDecimal getAdjustedBaseWageBeforeEtcHdpa() {
        return adjustedBaseWageBeforeEtcHdpa;
    }
    
    public void setAdjustedBaseWageBeforeEtcHdpa(BigDecimal adjustedBaseWageBeforeEtcHdpa) {
        this.adjustedBaseWageBeforeEtcHdpa = adjustedBaseWageBeforeEtcHdpa;
    }
}
