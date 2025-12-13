package com.test.prices.demo.application.service;

import com.test.prices.demo.application.command.GetPriceCommand;
import com.test.prices.demo.domain.model.Price;
import com.test.prices.demo.domain.model.vo.BrandId;
import com.test.prices.demo.domain.model.vo.Money;
import com.test.prices.demo.domain.model.vo.ProductId;
import com.test.prices.demo.domain.port.out.PriceRepositoryPort;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@ExtendWith(MockitoExtension.class)
class PriceUseCaseImplTest {

    @Mock
    private PriceRepositoryPort repositoryPort;

    @InjectMocks
    private PriceUseCaseImpl priceUseCase;


    @Test
    void getApplicablePrice() {
        var priceMock = new Price(1L, new BrandId(1L), new ProductId(35455L), 1L, LocalDateTime.parse("2020-06-14T00:00:00"), LocalDateTime.parse("2020-12-31T23:59:59"), new Money("EUR", new BigDecimal("35.50")), 1);
        Mockito.when(repositoryPort.findApplicablePrices(Mockito.any(), Mockito.anyLong(), Mockito.anyLong()))
                .thenReturn(List.of(priceMock));

        var command = new GetPriceCommand(1L, 1L, LocalDateTime.parse("2020-06-14T10:00:00"));
        var price = priceUseCase.getApplicablePrice(command);
        Assertions.assertNotNull(price);
    }
}