package com.QuantifyTradeAI.CollectorService.utils;

import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;

@Slf4j
public class ValueUtils {


    public static int convertValueFromStringToCents(String s) {
        try {
            var value = new BigDecimal(s);

            return value.multiply(BigDecimal.valueOf(100)).intValue();
        } catch (NumberFormatException e) {
            log.info("Error parsing string to cents: {}", e.getMessage());
            return 0;
        }
    }





}
