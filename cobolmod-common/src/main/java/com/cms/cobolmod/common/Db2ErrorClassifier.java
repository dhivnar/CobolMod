package com.cms.cobolmod.common;

import org.springframework.classify.Classifier;
import org.springframework.retry.RetryPolicy;
import org.springframework.retry.policy.SimpleRetryPolicy;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

public class Db2ErrorClassifier implements Classifier<Throwable, RetryPolicy> {
    private static final int DEADLOCK_ERROR_CODE = -911;
    private static final int ROLLBACK_ERROR_CODE = -913;
    private static final int MAX_RETRY_ATTEMPTS = 3;
    
    private final SimpleRetryPolicy retryPolicy;
    private final SimpleRetryPolicy noRetryPolicy;
    
    public Db2ErrorClassifier() {
        Map<Class<? extends Throwable>, Boolean> retryableExceptions = new HashMap<>();
        retryableExceptions.put(SQLException.class, true);
        
        this.retryPolicy = new SimpleRetryPolicy(MAX_RETRY_ATTEMPTS, retryableExceptions);
        this.noRetryPolicy = new SimpleRetryPolicy(1, retryableExceptions);
    }
    
    @Override
    public RetryPolicy classify(Throwable throwable) {
        if (throwable instanceof SQLException) {
            SQLException sqlException = (SQLException) throwable;
            int errorCode = sqlException.getErrorCode();
            
            if (errorCode == DEADLOCK_ERROR_CODE || errorCode == ROLLBACK_ERROR_CODE) {
                return retryPolicy;
            }
        }
        
        return noRetryPolicy;
    }
    
    public static boolean isRetryableError(SQLException e) {
        int errorCode = e.getErrorCode();
        return errorCode == DEADLOCK_ERROR_CODE || errorCode == ROLLBACK_ERROR_CODE;
    }
}
