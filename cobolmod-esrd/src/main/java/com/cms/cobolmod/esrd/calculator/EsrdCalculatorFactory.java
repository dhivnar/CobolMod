package com.cms.cobolmod.esrd.calculator;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Configuration
public class EsrdCalculatorFactory {
    
    @Bean
    public List<EsrdCalculator> esrdCalculators() {
        List<EsrdCalculator> calculators = new ArrayList<>();
        
        calculators.add(new Escal056Calculator());
        calculators.add(createGenericCalculator("C06.2", "1.0870", "0.9116"));
        calculators.add(createGenericCalculator("C07.0", "1.0870", "0.9116"));
        calculators.add(createGenericCalculator("C07.1", "1.0870", "0.9116"));
        calculators.add(createGenericCalculator("C08.0", "1.0870", "0.9116"));
        calculators.add(createGenericCalculator("C09.1", "1.0000", "1.0000"));
        calculators.add(createGenericCalculator("C10.0", "1.0000", "1.0000"));
        calculators.add(createGenericCalculator("C11.7", "1.0000", "1.0000"));
        calculators.add(createGenericCalculator("C12.2", "1.0000", "1.0000"));
        calculators.add(createGenericCalculator("C13.0", "1.0000", "1.0000"));
        calculators.add(createGenericCalculator("C14.0", "1.0000", "1.0000"));
        calculators.add(createGenericCalculator("C15.1", "1.0000", "1.0000"));
        calculators.add(createGenericCalculator("C16.0", "1.0000", "1.0000"));
        calculators.add(createGenericCalculator("C17.0", "1.0000", "1.0000"));
        calculators.add(createGenericCalculator("C18.0", "1.0000", "1.0000"));
        calculators.add(createGenericCalculator("C19.0", "1.0000", "1.0000"));
        calculators.add(createGenericCalculator("C20.0", "1.0000", "1.0000"));
        calculators.add(createGenericCalculator("C21.0", "1.0000", "1.0000"));
        calculators.add(new Escal212Calculator());
        
        return calculators;
    }
    
    private EsrdCalculator createGenericCalculator(String version, String drugAddon, String budgetNeutFactor) {
        return new GenericEsrdCalculator(
            version,
            new BigDecimal(drugAddon),
            new BigDecimal(budgetNeutFactor)
        );
    }
}
