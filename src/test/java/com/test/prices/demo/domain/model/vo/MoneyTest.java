package com.test.prices.demo.domain.model.vo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MoneyTest {

    @Test
    void test_acceptsValidValues() {
        Money money = new Money("USD", new java.math.BigDecimal("100.00"));
        assertEquals("USD", money.currency());
        assertEquals(new java.math.BigDecimal("100.00"), money.amount());
    }

    @Test
    void test_throwsOnNullCurrency() {
        var amount = new java.math.BigDecimal("100.00");
        assertThrows(IllegalArgumentException.class, () -> new Money(null,amount));
    }

    @Test
    void test_throwsOnBlankCurrency() {
        var amount =new java.math.BigDecimal("100.00");
        assertThrows(IllegalArgumentException.class, () -> new Money("   ",amount ));
    }

    @Test
    void test_throwsOnNullAmount() {
        assertThrows(IllegalArgumentException.class, () -> new Money("USD", null));
    }
}