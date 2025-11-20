package com.cms.cobolmod.esrd.domain;

import java.math.BigDecimal;

public class WageRateRecord {
    private BigDecimal rate1;
    private BigDecimal rate2;
    
    public WageRateRecord() {
    }
    
    public WageRateRecord(BigDecimal rate1, BigDecimal rate2) {
        this.rate1 = rate1;
        this.rate2 = rate2;
    }
    
    public BigDecimal getRate1() {
        return rate1;
    }
    
    public void setRate1(BigDecimal rate1) {
        this.rate1 = rate1;
    }
    
    public BigDecimal getRate2() {
        return rate2;
    }
    
    public void setRate2(BigDecimal rate2) {
        this.rate2 = rate2;
    }
}
