package com.test.prices.demo.domain.model.vo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class BrandIdTest {

    @Test
    void test_acceptsNonNull() {
        BrandId brandId = new BrandId(1L);
        assertEquals(1L, brandId.id());
    }

    @Test
    void test_throwsOnNull() {
        assertThrows(IllegalArgumentException.class, () -> new BrandId(null));
    }
}