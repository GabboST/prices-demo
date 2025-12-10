package com.test.prices.prices_demo;

import org.springframework.boot.SpringApplication;

public class TestPricesDemoApplication {

	public static void main(String[] args) {
		SpringApplication.from(PricesDemoApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
