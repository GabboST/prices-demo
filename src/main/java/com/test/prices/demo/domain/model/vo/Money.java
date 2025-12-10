package com.test.prices.demo.domain.model.vo;

import java.math.BigDecimal;

public record Money(String currency, BigDecimal amount) {


    public Money {
        if (currency == null || currency.isBlank()) {
            throw new IllegalArgumentException("Currency must not be null or blank");
        }
        if (amount == null) {
            throw new IllegalArgumentException("Amount must not be null");
        }
    }
}
