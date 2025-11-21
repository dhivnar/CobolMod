package com.esrd.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents the Composite CBSA (Core-Based Statistical Area) wage index table.
 * This class corresponds to the ESCOM151 COPY library (ESRD_Cobol.txt line 326).
 * 
 * The Composite CBSA wage index table is used for the Composite Rate payment system
 * from 2006 through 2013. It ceased to be updated beginning in 2014, although it is
 * still used through calendar year 2024. This table is limited to ten calendar years
 * worth of data to reduce memory usage.
 */
public class CompositeWageTable {
    
    /**
     * Represents a single Composite CBSA wage entry.
     */
    public static class CompositeWageEntry extends WageRecord {
        private String cbsaCode;
        private LocalDate effectiveDate;
        private Integer dateCode;
        private BigDecimal wageIndex;
        
        public CompositeWageEntry() {
            super();
        }
        
        public CompositeWageEntry(String cbsaCode, LocalDate effectiveDate, Integer dateCode, BigDecimal wageIndex) {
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
     * Represents a date entry in the Composite wage table.
     */
    public static class CompositeDateEntry {
        private LocalDate date;
        private Integer dateCode;
        
        public CompositeDateEntry() {
        }
        
        public CompositeDateEntry(LocalDate date, Integer dateCode) {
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
    
    private Map<String, List<CompositeWageEntry>> cbsaWageEntries;
    private List<CompositeDateEntry> dateEntries;
    
    public CompositeWageTable() {
        this.cbsaWageEntries = new HashMap<>();
        this.dateEntries = new ArrayList<>();
    }
    
    /**
     * Adds a Composite CBSA wage entry to the table.
     * 
     * @param entry the Composite CBSA wage entry to add
     */
    public void addEntry(CompositeWageEntry entry) {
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
    public void addDateEntry(CompositeDateEntry dateEntry) {
        dateEntries.add(dateEntry);
    }
    
    /**
     * Looks up Composite CBSA wage entries by CBSA code.
     * 
     * @param cbsaCode the CBSA code to look up
     * @return a list of wage entries for the CBSA code, or an empty list if not found
     */
    public List<CompositeWageEntry> lookupByCbsaCode(String cbsaCode) {
        List<CompositeWageEntry> entries = cbsaWageEntries.get(cbsaCode);
        return entries != null ? new ArrayList<>(entries) : new ArrayList<>();
    }
    
    /**
     * Looks up a Composite CBSA wage entry by CBSA code and effective date.
     * 
     * @param cbsaCode the CBSA code to look up
     * @param effectiveDate the effective date to match
     * @return the wage entry, or null if not found
     */
    public CompositeWageEntry lookupByCbsaCodeAndDate(String cbsaCode, LocalDate effectiveDate) {
        List<CompositeWageEntry> entries = cbsaWageEntries.get(cbsaCode);
        if (entries != null) {
            for (CompositeWageEntry entry : entries) {
                if (entry.getEffectiveDate().equals(effectiveDate)) {
                    return entry;
                }
            }
        }
        return null;
    }
    
    /**
     * Looks up a Composite CBSA wage entry by CBSA code and date code.
     * 
     * @param cbsaCode the CBSA code to look up
     * @param dateCode the date code to match
     * @return the wage entry, or null if not found
     */
    public CompositeWageEntry lookupByCbsaCodeAndDateCode(String cbsaCode, Integer dateCode) {
        List<CompositeWageEntry> entries = cbsaWageEntries.get(cbsaCode);
        if (entries != null) {
            for (CompositeWageEntry entry : entries) {
                if (entry.getDateCode().equals(dateCode)) {
                    return entry;
                }
            }
        }
        return null;
    }
    
    /**
     * Gets all Composite CBSA wage entries in the table.
     * 
     * @return a map of CBSA codes to lists of wage entries
     */
    public Map<String, List<CompositeWageEntry>> getAllEntries() {
        Map<String, List<CompositeWageEntry>> result = new HashMap<>();
        for (Map.Entry<String, List<CompositeWageEntry>> entry : cbsaWageEntries.entrySet()) {
            result.put(entry.getKey(), new ArrayList<>(entry.getValue()));
        }
        return result;
    }
    
    /**
     * Gets all date entries in the table.
     * 
     * @return a list of date entries
     */
    public List<CompositeDateEntry> getDateEntries() {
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
        for (List<CompositeWageEntry> entries : cbsaWageEntries.values()) {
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
