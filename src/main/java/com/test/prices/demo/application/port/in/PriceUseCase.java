package com.test.prices.demo.application.port.in;

import com.test.prices.demo.application.command.GetPriceCommand;
import com.test.prices.demo.domain.model.Price;

import java.util.Optional;

public interface PriceUseCase {

    Optional<Price> getApplicablePrice(GetPriceCommand getPriceCommand);
}
