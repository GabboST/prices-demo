package com.test.prices.demo.domain.model.vo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ProductIdTest {

    @org.junit.jupiter.api.Test
    void test_acceptsNonNull() {
        ProductId productId = new ProductId(1L);
        assertEquals(1L, productId.id());
    }

    @org.junit.jupiter.api.Test
    void test_throwsOnNull() {
        assertThrows(IllegalArgumentException.class, () -> new ProductId(null));
    }

}