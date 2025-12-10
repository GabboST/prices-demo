package com.test.prices.demo.domain.model.vo;

public record ProductId(Long id) {
    public ProductId {
        if (id == null) throw new IllegalArgumentException("ProductId must not be null");
    }
}
