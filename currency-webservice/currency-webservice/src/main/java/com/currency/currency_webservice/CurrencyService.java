package com.currency.currency_webservice;

import org.springframework.stereotype.Service;

@Service
public class CurrencyService {
    // USD to GBP
    public double usdToGbp(double amount) {
        return amount * 0.79;
    }

    // GBP to USD
    public double gbpToUsd(double amount) {
        return amount * 1.28;
    }

    // EUR to GBP
    public double eurToGbp(double amount) {
        return amount * 0.85;
    }

    // GBP to EUR
    public double gbpToEur(double amount) {
        return amount * 1.17;
    }
}
