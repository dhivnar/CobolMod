package com.cms.cobolmod.invoice.domain;

import com.cms.cobolmod.common.Money;

public class TaxResult {
    private final Money vatAmount;
    private final boolean success;
    
    public TaxResult(Money vatAmount, boolean success) {
        this.vatAmount = vatAmount;
        this.success = success;
    }
    
    public Money getVatAmount() {
        return vatAmount;
    }
    
    public boolean isSuccess() {
        return success;
    }
    
    public static TaxResult success(Money vatAmount) {
        return new TaxResult(vatAmount, true);
    }
    
    public static TaxResult failure() {
        return new TaxResult(Money.zero(), false);
    }
}
