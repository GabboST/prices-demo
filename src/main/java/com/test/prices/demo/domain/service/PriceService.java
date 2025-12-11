package com.test.prices.demo.domain.service;

import com.test.prices.demo.domain.model.Price;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class PriceService {

    private PriceService() {
    }

    public static Optional<Price> getPriceByPriority(List<Price> prices) {
        return prices.stream()
                .max(Comparator.comparing(Price::priority));
    }
}
