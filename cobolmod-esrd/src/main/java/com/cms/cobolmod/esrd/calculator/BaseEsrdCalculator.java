package com.cms.cobolmod.esrd.calculator;

import com.cms.cobolmod.esrd.domain.BillRecord;
import com.cms.cobolmod.esrd.domain.PpsData;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.math.RoundingMode;

public abstract class BaseEsrdCalculator implements EsrdCalculator {
    protected static final Logger logger = LoggerFactory.getLogger(BaseEsrdCalculator.class);
    protected static final int SCALE = 4;
    protected static final RoundingMode ROUNDING = RoundingMode.HALF_UP;
    
    protected int calculateAge(String throughDate, String dateOfBirth) {
        if (throughDate == null || dateOfBirth == null || 
            throughDate.length() < 8 || dateOfBirth.length() < 8) {
            return 0;
        }
        
        int throughYear = Integer.parseInt(throughDate.substring(0, 4));
        int throughMonth = Integer.parseInt(throughDate.substring(4, 6));
        int birthYear = Integer.parseInt(dateOfBirth.substring(0, 4));
        int birthMonth = Integer.parseInt(dateOfBirth.substring(4, 6));
        
        int age = throughYear - birthYear;
        if (birthMonth > throughMonth) {
            age--;
        }
        
        return age;
    }
    
    protected BigDecimal getAgeFactor(int age) {
        if (age < 18) {
            return new BigDecimal("1.620");
        } else if (age >= 18 && age < 45) {
            return new BigDecimal("1.223");
        } else if (age >= 45 && age < 60) {
            return new BigDecimal("1.055");
        } else if (age >= 60 && age < 70) {
            return new BigDecimal("1.000");
        } else if (age >= 70 && age < 80) {
            return new BigDecimal("1.094");
        } else {
            return new BigDecimal("1.174");
        }
    }
    
    protected BigDecimal calculateBsa(BigDecimal height, BigDecimal weight) {
        if (height == null || weight == null || 
            height.compareTo(BigDecimal.ZERO) <= 0 || 
            weight.compareTo(BigDecimal.ZERO) <= 0) {
            return BigDecimal.ZERO;
        }
        
        BigDecimal heightCm = height.multiply(new BigDecimal("2.54"));
        BigDecimal weightKg = weight.multiply(new BigDecimal("0.453592"));
        
        BigDecimal product = heightCm.multiply(weightKg);
        double bsaValue = Math.sqrt(product.divide(new BigDecimal("3600"), 10, ROUNDING).doubleValue());
        
        return new BigDecimal(bsaValue).setScale(SCALE, ROUNDING);
    }
    
    protected BigDecimal calculateBmi(BigDecimal height, BigDecimal weight) {
        if (height == null || weight == null || 
            height.compareTo(BigDecimal.ZERO) <= 0 || 
            weight.compareTo(BigDecimal.ZERO) <= 0) {
            return BigDecimal.ZERO;
        }
        
        BigDecimal heightMeters = height.multiply(new BigDecimal("0.0254"));
        BigDecimal weightKg = weight.multiply(new BigDecimal("0.453592"));
        
        BigDecimal heightSquared = heightMeters.multiply(heightMeters);
        return weightKg.divide(heightSquared, SCALE, ROUNDING);
    }
    
    protected BigDecimal getBsaFactor(BigDecimal bsa) {
        if (bsa.compareTo(new BigDecimal("2.00")) > 0) {
            return new BigDecimal("1.067");
        } else if (bsa.compareTo(new BigDecimal("1.50")) > 0) {
            return new BigDecimal("1.000");
        } else {
            return new BigDecimal("0.933");
        }
    }
    
    protected BigDecimal getBmiFactor(BigDecimal bmi) {
        if (bmi.compareTo(new BigDecimal("25.00")) > 0) {
            return new BigDecimal("1.000");
        } else {
            return new BigDecimal("0.933");
        }
    }
    
    protected void performInitialEdits(BillRecord billRecord, PpsData ppsData) {
        if (!"40".equals(billRecord.getProviderType()) && 
            !"41".equals(billRecord.getProviderType())) {
            ppsData.setReturnCode(52);
            return;
        }
        
        if (billRecord.getSpecialPaymentIndicator() != null &&
            !"1".equals(billRecord.getSpecialPaymentIndicator()) &&
            !" ".equals(billRecord.getSpecialPaymentIndicator())) {
            ppsData.setReturnCode(53);
            return;
        }
        
        if (billRecord.getDateOfBirth() == null || 
            "00000000".equals(billRecord.getDateOfBirth())) {
            ppsData.setReturnCode(54);
            return;
        }
        
        if (billRecord.getPatientWeight() == null || 
            billRecord.getPatientWeight().compareTo(BigDecimal.ZERO) == 0) {
            ppsData.setReturnCode(55);
            return;
        }
        
        if (billRecord.getPatientHeight() == null || 
            billRecord.getPatientHeight().compareTo(BigDecimal.ZERO) == 0) {
            ppsData.setReturnCode(56);
            return;
        }
        
        String revCode = billRecord.getRevenueCode();
        if (revCode == null || 
            (!revCode.startsWith("0821") && !revCode.startsWith("0831") && 
             !revCode.startsWith("0841") && !revCode.startsWith("0851") &&
             !revCode.startsWith("0880") && !revCode.startsWith("0881"))) {
            ppsData.setReturnCode(57);
            return;
        }
        
        String condCode = billRecord.getConditionCode();
        if (condCode != null && 
            !"73".equals(condCode) && !"74".equals(condCode) && !"  ".equals(condCode)) {
            ppsData.setReturnCode(58);
            return;
        }
        
        if (billRecord.getPatientHeight().compareTo(new BigDecimal("300.00")) > 0) {
            ppsData.setReturnCode(71);
            return;
        }
        
        if (billRecord.getPatientWeight().compareTo(new BigDecimal("500.00")) > 0) {
            ppsData.setReturnCode(72);
        }
    }
}
