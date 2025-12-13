package com.test.prices.demo.domain.port.out;

import com.test.prices.demo.domain.model.Price;

import java.time.LocalDateTime;
import java.util.List;

public interface PriceRepositoryPort {
    List<Price> findApplicablePrices(LocalDateTime applicationDate, Long productId, Long brandId);
}
