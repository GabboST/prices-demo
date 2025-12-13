package com.test.prices.demo.infrastructure.adapter.out.persistence.mapper;

import com.test.prices.demo.domain.model.Price;
import com.test.prices.demo.domain.model.vo.BrandId;
import com.test.prices.demo.domain.model.vo.Money;
import com.test.prices.demo.domain.model.vo.ProductId;
import com.test.prices.demo.infrastructure.adapter.out.persistence.entity.PriceEntity;

public class PriceMapper {

    private PriceMapper() {
    }

    public static Price toDomain(PriceEntity entity) {

        return new Price(
                entity.getId(),
                new BrandId(entity.getBrandId()),
                new ProductId(entity.getProductId()),
                entity.getPriceList(),
                entity.getStartDate(),
                entity.getEndDate(),
                new Money(entity.getCurrency(), entity.getPrice()),
                entity.getPriority()
        );
    }
}
