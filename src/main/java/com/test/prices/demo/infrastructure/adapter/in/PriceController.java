package com.test.prices.demo.infrastructure.adapter.in;

import com.test.prices.demo.application.command.GetPriceCommand;
import com.test.prices.demo.domain.port.in.PriceUseCase;
import com.test.prices.demo.infrastructure.adapter.in.rest.dto.PriceResponse;
import com.test.prices.demo.infrastructure.adapter.in.rest.mapper.PriceRequest;
import com.test.prices.demo.infrastructure.adapter.in.rest.mapper.PriceRestMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/v1/prices")
@RequiredArgsConstructor
@Slf4j
@Validated
public class PriceController {

    private final PriceUseCase priceUseCase;
    private final PriceRestMapper mapper;

    @GetMapping
    public ResponseEntity<PriceResponse> getPrice(@Valid @ModelAttribute PriceRequest request) {

        log.info("applicationDate={}, productId={}, brandId={}",
                request.getApplicationDate(), request.getProductId(), request.getBrandId());

        var priceCommand = new GetPriceCommand(request.getProductId(), request.getBrandId(), request.getApplicationDate());

        var price = priceUseCase.getApplicablePrice(priceCommand);

        return price
                .map(mapper::toResponse)
                .map(ResponseEntity::ok)
                .orElseGet(() -> {
                    log.debug("not price found for criteria");
                    return ResponseEntity.notFound().build();
                });
    }

}
