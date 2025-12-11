package com.test.prices.demo.infrastructure.adapter.in.rest;

import com.test.prices.demo.infrastructure.adapter.in.rest.dto.PriceResponse;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class PriceControllerTest {

    @Autowired
    private TestRestTemplate restTemplate;

    private static final Long PRODUCT_ID = 35455L;
    private static final Long BRAND_ID = 1L;

    @Test
    @DisplayName("Test 1: petición a las 10:00 del día 14")
    void test1_10AMDay14() {
        assertPrice("2020-06-14T10:00:00", PRODUCT_ID, BRAND_ID, new BigDecimal("35.50"));
    }

    @Test
    @DisplayName("Test 2: petición a las 16:00 del día 14")
    void test2_4PMDay14() {
        assertPrice("2020-06-14T16:00:00", PRODUCT_ID, BRAND_ID, new BigDecimal("25.45"));
    }

    @Test
    @DisplayName("Test 3: petición a las 21:00 del día 14")
    void test3_9PMDay14() {
        assertPrice("2020-06-14T21:00:00", PRODUCT_ID, BRAND_ID, new BigDecimal("35.50"));
    }

    @Test
    @DisplayName("Test 4: petición a las 10:00 del día 15")
    void test4_10AMDay15() {
        assertPrice("2020-06-15T10:00:00", PRODUCT_ID, BRAND_ID, new BigDecimal("30.50"));
    }

    @Test
    @DisplayName("Test 5: petición a las 21:00 del día 16")
    void test5_9PMDay16() {
        assertPrice("2020-06-16T21:00:00", PRODUCT_ID, BRAND_ID, new BigDecimal("38.95"));
    }

    @Test
    @DisplayName("Producto no encontrado")
    void testProductNotFound() {
        String url = buildUrl("2020-06-14T10:00:00", 99999L, BRAND_ID);
        ResponseEntity<PriceResponse> response = restTemplate.getForEntity(url, PriceResponse.class);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    private void assertPrice(String date, Long productId, Long brandId, BigDecimal expectedPrice) {
        String url = buildUrl(date, productId, brandId);
        ResponseEntity<PriceResponse> response = restTemplate.getForEntity(url, PriceResponse.class);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(productId, response.getBody().productId());
        assertEquals(expectedPrice, response.getBody().price());
    }

    private String buildUrl(String date, Long productId, Long brandId) {
        return String.format("/api/v1/prices/applicable?applicationDate=%s&productId=%d&brandId=%d",
                date, productId, brandId);
    }
}
