package com.test.prices.demo.domain.model.vo;

public record BrandId(Long id) {

    public BrandId {
        if (id == null) throw new IllegalArgumentException();
    }

}
