package com.currency.currency_webservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CurrencyWebserviceApplication {

	public static void main(String[] args) {

		SpringApplication.run(CurrencyWebserviceApplication.class, args);
		System.out.println("Currency Web Service started!");
	}
}
