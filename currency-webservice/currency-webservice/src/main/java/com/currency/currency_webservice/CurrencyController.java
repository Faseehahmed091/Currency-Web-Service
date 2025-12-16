package com.currency.currency_webservice;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/currency")

public class CurrencyController {
    private final CurrencyService currencyService;

    public CurrencyController(CurrencyService currencyService) {
        this.currencyService = currencyService;
    }

    @GetMapping("/usd-to-gbp")
    public double usdToGbp(@RequestParam double amount) {
        return currencyService.usdToGbp(amount);
    }

    @GetMapping("/gbp-to-usd")
    public double gbpToUsd(@RequestParam double amount) {
        return currencyService.gbpToUsd(amount);
    }

    @GetMapping("/eur-to-gbp")
    public double eurToGbp(@RequestParam double amount) {
        return currencyService.eurToGbp(amount);
    }

    @GetMapping("/gbp-to-eur")
    public double gbpToEur(@RequestParam double amount) {
        return currencyService.gbpToEur(amount);
    }
}
