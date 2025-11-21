package com.esrd.model;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Base class for wage index records from the COBOL ESRD payment calculation system.
 * This class corresponds to the wage record structures in WAGECPY (ESRD_Cobol.txt lines 344-345).
 * 
 * Represents common wage index fields used across different wage table types (MSA, Composite, Bundled).
 */
public abstract class WageRecord {
    
    private String locationCode;
    private LocalDate effectiveDate;
    private BigDecimal wageIndex;
    
    public WageRecord() {
    }
    
    public WageRecord(String locationCode, LocalDate effectiveDate, BigDecimal wageIndex) {
        this.locationCode = locationCode;
        this.effectiveDate = effectiveDate;
        this.wageIndex = wageIndex;
    }
    
    /**
     * Gets the location code (MSA or CBSA code).
     * 
     * @return the location code
     */
    public String getLocationCode() {
        return locationCode;
    }
    
    /**
     * Sets the location code (MSA or CBSA code).
     * 
     * @param locationCode the location code
     */
    public void setLocationCode(String locationCode) {
        this.locationCode = locationCode;
    }
    
    /**
     * Gets the effective date for this wage index.
     * 
     * @return the effective date
     */
    public LocalDate getEffectiveDate() {
        return effectiveDate;
    }
    
    /**
     * Sets the effective date for this wage index.
     * 
     * @param effectiveDate the effective date
     */
    public void setEffectiveDate(LocalDate effectiveDate) {
        this.effectiveDate = effectiveDate;
    }
    
    /**
     * Gets the wage index value.
     * 
     * @return the wage index value
     */
    public BigDecimal getWageIndex() {
        return wageIndex;
    }
    
    /**
     * Sets the wage index value.
     * 
     * @param wageIndex the wage index value
     */
    public void setWageIndex(BigDecimal wageIndex) {
        this.wageIndex = wageIndex;
    }
}
