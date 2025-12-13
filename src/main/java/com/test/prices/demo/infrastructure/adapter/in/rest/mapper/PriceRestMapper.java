package com.test.prices.demo.infrastructure.adapter.in.rest.mapper;

import com.test.prices.demo.domain.model.Price;
import com.test.prices.demo.infrastructure.adapter.in.rest.dto.PriceResponse;

public class PriceRestMapper {

    private PriceRestMapper() {
    }

    public static PriceResponse toResponse(Price price) {

        return new PriceResponse(
                price.id(),
                price.productId().id(),
                price.brandId().id(),
                price.priceList(),
                price.startDate(),
                price.endDate(),
                price.money().amount()
        );


    }
}