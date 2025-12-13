package com.test.prices.demo.infrastructure.adapter.in.rest;

import com.test.prices.demo.application.command.GetPriceCommand;
import com.test.prices.demo.application.port.in.PriceUseCase;
import com.test.prices.demo.infrastructure.adapter.in.rest.dto.PriceResponse;
import com.test.prices.demo.infrastructure.adapter.in.rest.mapper.PriceRestMapper;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/v1/prices")
@RequiredArgsConstructor
@Slf4j
@Validated
public class PriceController {

    private final PriceUseCase priceUseCase;

    @GetMapping(value = "/applicable")
    public ResponseEntity<PriceResponse> getApplicablePrice(
           @RequestParam @NotNull @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime applicationDate,
           @RequestParam @NotNull Long productId,
           @RequestParam @NotNull Long brandId) {

        log.info("PriceController.getApplicablePrice request applicationDate={}, productId={}, brandId={}",
                applicationDate, productId, brandId);

        var priceCommand = new GetPriceCommand(productId, brandId, applicationDate);

        var price = priceUseCase.getApplicablePrice(priceCommand);

        return price
                .map(PriceRestMapper::toResponse)
                .map(ResponseEntity::ok)
                .orElseGet(() -> {
                    log.debug("PriceController.getApplicablePrice not price found for criteria");
                    return ResponseEntity.notFound().build();
                });
    }

}
