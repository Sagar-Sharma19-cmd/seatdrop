package com.sagar.seatdrop.controller;

import com.sagar.seatdrop.pricing.PricesResponse;
import com.sagar.seatdrop.pricing.PricingService;
import com.sagar.seatdrop.pricing.SeatType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Qualifier;

@RestController
@RequestMapping("/api")
public class PriceController {

    private final PricingService pricingService;   // depends on the INTERFACE

    public PriceController(@Qualifier("standardPricingService") PricingService pricingService) {
        this.pricingService = pricingService;
        System.out.println(">>> PriceController got: "
                + pricingService.getClass().getSimpleName());
    }

    @GetMapping("/prices")
    public PricesResponse prices() {
        return new PricesResponse(
                pricingService.priceFor(SeatType.REGULAR),
                pricingService.priceFor(SeatType.PREMIUM),
                pricingService.priceFor(SeatType.VIP));
    }
}