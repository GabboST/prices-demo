package com.test.prices.demo.infrastructure.adapter.out.persistence;

import com.test.prices.demo.domain.model.Price;
import com.test.prices.demo.domain.port.out.PriceRepositoryPort;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class PriceRepositoryAdapterTest {

    @Autowired
    private PriceRepositoryPort repository;

    @Test
    @DisplayName("should find prices applicable for given date, product and brand")
    void findApplicablePrices() {
        LocalDateTime date = LocalDateTime.of(2020, 6, 14, 10, 0);
        Long productId = 35455L;
        Long brandId = 1L;

        List<Price> prices = repository.findApplicablePrices(date, productId, brandId);

        assertFalse(prices.isEmpty());
        assertEquals(productId, prices.get(0).productId().id());
        assertEquals(brandId, prices.get(0).brandId().id());
    }

    @Test
    @DisplayName("should find multiple prices when given date, product and brand match")
    void shouldFindMultiplePricesWhenOverlapping() {
        LocalDateTime date = LocalDateTime.of(2020, 6, 14, 16, 0);
        Long productId = 35455L;
        Long brandId = 1L;

        List<Price> prices = repository.findApplicablePrices(date,productId, brandId);

        assertFalse(prices.isEmpty());
        assertEquals(productId, prices.get(0).productId().id());
        assertEquals(brandId, prices.get(0).brandId().id());
        assertEquals(2, prices.size());
    }

    @Test
    @DisplayName("should not find price for non-existent product")
    void shouldNotFindPricesForNonExistentProduct() {
        LocalDateTime date = LocalDateTime.of(2020, 6, 14, 10, 0);
        Long productId = 99999L;
        Long brandId = 1L;

        List<Price> prices = repository.findApplicablePrices(date, productId, brandId);

        assertTrue(prices.isEmpty());
    }

    @Test
    @DisplayName("Should not find price for non date range")
    void shouldNotFindPricesOutsideDateRange() {
        LocalDateTime date = LocalDateTime.of(2019, 1, 1, 10, 0);
        Long productId = 35455L;
        Long brandId = 1L;
        List<Price> prices = repository.findApplicablePrices(date, productId, brandId);
        assertTrue(prices.isEmpty());
    }


}