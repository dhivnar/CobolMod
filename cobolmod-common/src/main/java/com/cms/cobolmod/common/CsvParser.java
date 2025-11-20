package com.cms.cobolmod.common;

import java.util.ArrayList;
import java.util.List;

public final class CsvParser {
    private CsvParser() {
    }
    
    public static String[] parseLine(String line, int expectedFieldCount) {
        if (line == null) {
            throw new IllegalArgumentException("Line cannot be null");
        }
        
        String[] fields = line.split(",", -1);
        
        if (fields.length != expectedFieldCount) {
            throw new IllegalArgumentException(
                String.format("Expected %d fields but found %d", expectedFieldCount, fields.length));
        }
        
        return fields;
    }
    
    public static String formatLine(String... fields) {
        return String.join(",", fields);
    }
    
    public static String formatErrorLine(String originalLine, String errorMessage) {
        return originalLine + "|" + errorMessage;
    }
}
