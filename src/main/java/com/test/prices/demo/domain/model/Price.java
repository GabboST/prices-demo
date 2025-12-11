package com.test.prices.demo.domain.model;

import com.test.prices.demo.domain.model.vo.BrandId;
import com.test.prices.demo.domain.model.vo.Money;
import com.test.prices.demo.domain.model.vo.ProductId;

import java.time.LocalDateTime;

public record Price(Long id, BrandId brandId,
                    ProductId productId,
                    Long priceList,
                    LocalDateTime startDate,
                    LocalDateTime endDate,
                    Money money,
                    Integer priority) {
}
