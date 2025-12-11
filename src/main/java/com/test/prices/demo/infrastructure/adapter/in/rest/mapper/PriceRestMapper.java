package com.test.prices.demo.infrastructure.adapter.in.rest.mapper;

import com.test.prices.demo.domain.model.Price;
import com.test.prices.demo.infrastructure.adapter.in.rest.dto.PriceResponse;
import org.springframework.stereotype.Component;

@Component
public class PriceRestMapper {
    public PriceResponse toResponse(Price price) {
        if (price == null) {
            return null;
        }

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