package com.sagar.seatdrop.pricing;

import org.springframework.stereotype.Service;

@Service
public class StandardPricingService implements PricingService {

    public StandardPricingService() {
        System.out.println(">>> StandardPricingService created by Spring");
    }

    @Override
    public int priceFor(SeatType type) {
        return switch (type) {
            case REGULAR -> 500;
            case PREMIUM -> 1200;
            case VIP -> 2500;
        };
    }
}