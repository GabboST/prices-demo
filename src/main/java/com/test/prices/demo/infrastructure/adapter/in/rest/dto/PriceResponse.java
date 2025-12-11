package com.test.prices.demo.infrastructure.adapter.in.rest.dto;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;


public record PriceResponse(Long id, Long productId, Long brandId, Long priceList,
                            @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime startDate,
                            @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime endDate, BigDecimal price) {


}
