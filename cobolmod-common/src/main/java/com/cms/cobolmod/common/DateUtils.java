package com.cms.cobolmod.common;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

public final class DateUtils {
    private static final DateTimeFormatter YYYY_MM_DD_FORMATTER = 
        DateTimeFormatter.ofPattern("uuuu-MM-dd")
            .withResolverStyle(ResolverStyle.STRICT);
    
    private DateUtils() {
    }
    
    public static LocalDate parseYyyyMmDd(String dateStr) {
        if (dateStr == null || dateStr.trim().isEmpty()) {
            throw new IllegalArgumentException("Date string cannot be null or empty");
        }
        
        try {
            return LocalDate.parse(dateStr, YYYY_MM_DD_FORMATTER);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Invalid date format: " + dateStr + 
                ". Expected format: YYYY-MM-DD", e);
        }
    }
    
    public static String formatYyyyMmDd(LocalDate date) {
        if (date == null) {
            throw new IllegalArgumentException("Date cannot be null");
        }
        return date.format(YYYY_MM_DD_FORMATTER);
    }
    
    public static boolean isValidYyyyMmDdFormat(String dateStr) {
        if (dateStr == null || dateStr.length() != 10) {
            return false;
        }
        
        if (dateStr.charAt(4) != '-' || dateStr.charAt(7) != '-') {
            return false;
        }
        
        try {
            parseYyyyMmDd(dateStr);
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }
    
    public static int compareAsNumeric(String date1, String date2) {
        String numeric1 = date1.replace("-", "");
        String numeric2 = date2.replace("-", "");
        return Long.compare(Long.parseLong(numeric1), Long.parseLong(numeric2));
    }
}
