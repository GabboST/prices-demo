package com.test.prices.demo.application.command;

import java.time.LocalDateTime;

public record GetPriceCommand(Long productId, Long brandId, LocalDateTime applicationDate) {

    public GetPriceCommand {
        if (applicationDate == null || productId == null || brandId == null) {
            throw new IllegalArgumentException("all field of GetPriceCommand are required");
        }
    }
}
