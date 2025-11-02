package com.stocktrading;

import org.springframework.boot.SpringApplication;

public class TestStockTradingApplication {

	public static void main(String[] args) {
		SpringApplication.from(StockTradingApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
