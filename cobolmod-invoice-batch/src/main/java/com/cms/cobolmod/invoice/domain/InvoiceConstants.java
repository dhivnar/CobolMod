package com.cms.cobolmod.invoice.domain;

import com.cms.cobolmod.common.Money;
import java.math.BigDecimal;

public final class InvoiceConstants {
    public static final int MAX_INPUT_RECORDS = 3000;
    public static final Money MAX_PAYMENT_AMOUNT = Money.of(new BigDecimal("999999999.99"));
    public static final int DEADLOCK_SQLCODE = -911;
    public static final int ROLLBACK_SQLCODE = -913;
    public static final int DEADLOCK_RETRY_SECONDS = 30;
    public static final int MAX_RETRY_ATTEMPTS = 3;
    
    private InvoiceConstants() {
    }
}
