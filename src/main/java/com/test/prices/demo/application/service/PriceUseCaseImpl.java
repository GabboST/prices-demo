package com.test.prices.demo.application.service;

import com.test.prices.demo.application.command.GetPriceCommand;
import com.test.prices.demo.domain.model.Price;
import com.test.prices.demo.application.port.in.PriceUseCase;
import com.test.prices.demo.domain.port.out.PriceRepositoryPort;
import com.test.prices.demo.domain.service.PriceService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class PriceUseCaseImpl implements PriceUseCase {

    private final PriceRepositoryPort priceRepositoryPort;

    @Override
    public Optional<Price> getApplicablePrice(GetPriceCommand command) {
        log.debug("PriceUseCaseImpl.getApplicablePrice getting price for command {}", command);

        var applicablePrices = priceRepositoryPort.findApplicablePrices(command.applicationDate(), command.productId(), command.brandId());
        log.debug("PriceUseCaseImpl.getApplicablePrice prices founded {}", applicablePrices);
        return PriceService.getPriceByPriority(applicablePrices);
    }

}
