package com.esrd.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

/**
 * Represents the MSA (Metropolitan Statistical Area) wage index table.
 * This class corresponds to the ESWRT151 COPY library (ESRD_Cobol.txt line 315).
 * 
 * The MSA wage index table is used for 2005 claims and is no longer updated.
 * It contains wage-adjusted rates for different MSA codes.
 */
public class MsaWageTable {
    
    /**
     * Represents a single MSA wage entry.
     */
    public static class MsaWageEntry extends WageRecord {
        private String msaCode;
        private BigDecimal rate1;
        private BigDecimal rate2;
        
        public MsaWageEntry() {
            super();
        }
        
        public MsaWageEntry(String msaCode, LocalDate effectiveDate, BigDecimal rate1, BigDecimal rate2) {
            super(msaCode, effectiveDate, rate1);
            this.msaCode = msaCode;
            this.rate1 = rate1;
            this.rate2 = rate2;
        }
        
        public String getMsaCode() {
            return msaCode;
        }
        
        public void setMsaCode(String msaCode) {
            this.msaCode = msaCode;
            setLocationCode(msaCode);
        }
        
        public BigDecimal getRate1() {
            return rate1;
        }
        
        public void setRate1(BigDecimal rate1) {
            this.rate1 = rate1;
            setWageIndex(rate1);
        }
        
        public BigDecimal getRate2() {
            return rate2;
        }
        
        public void setRate2(BigDecimal rate2) {
            this.rate2 = rate2;
        }
    }
    
    private Map<String, MsaWageEntry> msaWageEntries;
    private LocalDate effectiveDate;
    
    public MsaWageTable() {
        this.msaWageEntries = new HashMap<>();
    }
    
    /**
     * Adds an MSA wage entry to the table.
     * 
     * @param entry the MSA wage entry to add
     */
    public void addEntry(MsaWageEntry entry) {
        msaWageEntries.put(entry.getMsaCode(), entry);
    }
    
    /**
     * Looks up an MSA wage entry by MSA code.
     * 
     * @param msaCode the MSA code to look up
     * @return the MSA wage entry, or null if not found
     */
    public MsaWageEntry lookupByMsaCode(String msaCode) {
        return msaWageEntries.get(msaCode);
    }
    
    /**
     * Gets all MSA wage entries in the table.
     * 
     * @return a map of MSA codes to wage entries
     */
    public Map<String, MsaWageEntry> getAllEntries() {
        return new HashMap<>(msaWageEntries);
    }
    
    /**
     * Gets the effective date for this wage table.
     * 
     * @return the effective date
     */
    public LocalDate getEffectiveDate() {
        return effectiveDate;
    }
    
    /**
     * Sets the effective date for this wage table.
     * 
     * @param effectiveDate the effective date
     */
    public void setEffectiveDate(LocalDate effectiveDate) {
        this.effectiveDate = effectiveDate;
    }
    
    /**
     * Gets the number of entries in the table.
     * 
     * @return the number of entries
     */
    public int size() {
        return msaWageEntries.size();
    }
    
    /**
     * Checks if the table contains an entry for the given MSA code.
     * 
     * @param msaCode the MSA code to check
     * @return true if the table contains an entry for the MSA code, false otherwise
     */
    public boolean containsMsaCode(String msaCode) {
        return msaWageEntries.containsKey(msaCode);
    }
}
