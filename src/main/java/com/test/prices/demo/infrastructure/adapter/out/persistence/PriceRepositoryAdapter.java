package com.test.prices.demo.infrastructure.adapter.out.persistence;

import com.test.prices.demo.domain.model.Price;
import com.test.prices.demo.domain.port.out.PriceRepositoryPort;
import com.test.prices.demo.infrastructure.adapter.out.persistence.mapper.PriceMapper;
import com.test.prices.demo.infrastructure.adapter.out.persistence.repository.PriceJpaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
@Slf4j
@RequiredArgsConstructor
public class PriceRepositoryAdapter implements PriceRepositoryPort {

    private final PriceJpaRepository jpaRepository;

    @Override
    public List<Price> findApplicablePrices(LocalDateTime applicationDate, Long productId, Long brandId) {
        log.debug("PriceRepositoryAdapter.findApplicablePrices  searching in BD for: productId={}, brandId={}, date={}",
                productId, brandId, applicationDate);

        return jpaRepository.findApplicablePrice(productId, brandId, applicationDate)
                .stream()
                .map(PriceMapper::toDomain)
                .toList();
    }
}
