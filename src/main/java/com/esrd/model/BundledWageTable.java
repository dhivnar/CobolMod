package com.esrd.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents the Bundled CBSA (Core-Based Statistical Area) wage index table.
 * This class corresponds to the ESBUN210 COPY library (ESRD_Cobol.txt line 340).
 * 
 * The Bundled CBSA wage index table is used for the new Bundled payment system
 * (also called PPS) effective January 1, 2011. The wage indices are derived in a
 * different manner than the Composite CBSA table. This table supersedes the old
 * CBSA table starting in calendar year 2014. Unless policies change, this table
 * is limited to ten calendar years worth of data to reduce memory usage.
 */
public class BundledWageTable {
    
    /**
     * Represents a single Bundled CBSA wage entry.
     */
    public static class BundledWageEntry extends WageRecord {
        private String cbsaCode;
        private LocalDate effectiveDate;
        private Integer dateCode;
        private BigDecimal wageIndex;
        
        public BundledWageEntry() {
            super();
        }
        
        public BundledWageEntry(String cbsaCode, LocalDate effectiveDate, Integer dateCode, BigDecimal wageIndex) {
            super(cbsaCode, effectiveDate, wageIndex);
            this.cbsaCode = cbsaCode;
            this.effectiveDate = effectiveDate;
            this.dateCode = dateCode;
            this.wageIndex = wageIndex;
        }
        
        public String getCbsaCode() {
            return cbsaCode;
        }
        
        public void setCbsaCode(String cbsaCode) {
            this.cbsaCode = cbsaCode;
            setLocationCode(cbsaCode);
        }
        
        @Override
        public LocalDate getEffectiveDate() {
            return effectiveDate;
        }
        
        @Override
        public void setEffectiveDate(LocalDate effectiveDate) {
            this.effectiveDate = effectiveDate;
        }
        
        public Integer getDateCode() {
            return dateCode;
        }
        
        public void setDateCode(Integer dateCode) {
            this.dateCode = dateCode;
        }
        
        @Override
        public BigDecimal getWageIndex() {
            return wageIndex;
        }
        
        @Override
        public void setWageIndex(BigDecimal wageIndex) {
            this.wageIndex = wageIndex;
        }
    }
    
    /**
     * Represents a date entry in the Bundled wage table.
     */
    public static class BundledDateEntry {
        private LocalDate date;
        private Integer dateCode;
        
        public BundledDateEntry() {
        }
        
        public BundledDateEntry(LocalDate date, Integer dateCode) {
            this.date = date;
            this.dateCode = dateCode;
        }
        
        public LocalDate getDate() {
            return date;
        }
        
        public void setDate(LocalDate date) {
            this.date = date;
        }
        
        public Integer getDateCode() {
            return dateCode;
        }
        
        public void setDateCode(Integer dateCode) {
            this.dateCode = dateCode;
        }
    }
    
    private Map<String, List<BundledWageEntry>> cbsaWageEntries;
    private List<BundledDateEntry> dateEntries;
    
    public BundledWageTable() {
        this.cbsaWageEntries = new HashMap<>();
        this.dateEntries = new ArrayList<>();
    }
    
    /**
     * Adds a Bundled CBSA wage entry to the table.
     * 
     * @param entry the Bundled CBSA wage entry to add
     */
    public void addEntry(BundledWageEntry entry) {
        String cbsaCode = entry.getCbsaCode();
        if (!cbsaWageEntries.containsKey(cbsaCode)) {
            cbsaWageEntries.put(cbsaCode, new ArrayList<>());
        }
        cbsaWageEntries.get(cbsaCode).add(entry);
    }
    
    /**
     * Adds a date entry to the table.
     * 
     * @param dateEntry the date entry to add
     */
    public void addDateEntry(BundledDateEntry dateEntry) {
        dateEntries.add(dateEntry);
    }
    
    /**
     * Looks up Bundled CBSA wage entries by CBSA code.
     * 
     * @param cbsaCode the CBSA code to look up
     * @return a list of wage entries for the CBSA code, or an empty list if not found
     */
    public List<BundledWageEntry> lookupByCbsaCode(String cbsaCode) {
        List<BundledWageEntry> entries = cbsaWageEntries.get(cbsaCode);
        return entries != null ? new ArrayList<>(entries) : new ArrayList<>();
    }
    
    /**
     * Looks up a Bundled CBSA wage entry by CBSA code and effective date.
     * 
     * @param cbsaCode the CBSA code to look up
     * @param effectiveDate the effective date to match
     * @return the wage entry, or null if not found
     */
    public BundledWageEntry lookupByCbsaCodeAndDate(String cbsaCode, LocalDate effectiveDate) {
        List<BundledWageEntry> entries = cbsaWageEntries.get(cbsaCode);
        if (entries != null) {
            for (BundledWageEntry entry : entries) {
                if (entry.getEffectiveDate().equals(effectiveDate)) {
                    return entry;
                }
            }
        }
        return null;
    }
    
    /**
     * Looks up a Bundled CBSA wage entry by CBSA code and date code.
     * 
     * @param cbsaCode the CBSA code to look up
     * @param dateCode the date code to match
     * @return the wage entry, or null if not found
     */
    public BundledWageEntry lookupByCbsaCodeAndDateCode(String cbsaCode, Integer dateCode) {
        List<BundledWageEntry> entries = cbsaWageEntries.get(cbsaCode);
        if (entries != null) {
            for (BundledWageEntry entry : entries) {
                if (entry.getDateCode().equals(dateCode)) {
                    return entry;
                }
            }
        }
        return null;
    }
    
    /**
     * Gets all Bundled CBSA wage entries in the table.
     * 
     * @return a map of CBSA codes to lists of wage entries
     */
    public Map<String, List<BundledWageEntry>> getAllEntries() {
        Map<String, List<BundledWageEntry>> result = new HashMap<>();
        for (Map.Entry<String, List<BundledWageEntry>> entry : cbsaWageEntries.entrySet()) {
            result.put(entry.getKey(), new ArrayList<>(entry.getValue()));
        }
        return result;
    }
    
    /**
     * Gets all date entries in the table.
     * 
     * @return a list of date entries
     */
    public List<BundledDateEntry> getDateEntries() {
        return new ArrayList<>(dateEntries);
    }
    
    /**
     * Gets the number of unique CBSA codes in the table.
     * 
     * @return the number of unique CBSA codes
     */
    public int size() {
        return cbsaWageEntries.size();
    }
    
    /**
     * Gets the total number of wage entries in the table.
     * 
     * @return the total number of wage entries
     */
    public int totalEntries() {
        int count = 0;
        for (List<BundledWageEntry> entries : cbsaWageEntries.values()) {
            count += entries.size();
        }
        return count;
    }
    
    /**
     * Checks if the table contains an entry for the given CBSA code.
     * 
     * @param cbsaCode the CBSA code to check
     * @return true if the table contains an entry for the CBSA code, false otherwise
     */
    public boolean containsCbsaCode(String cbsaCode) {
        return cbsaWageEntries.containsKey(cbsaCode);
    }
}
