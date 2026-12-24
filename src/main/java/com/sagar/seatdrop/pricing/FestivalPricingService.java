package com.sagar.seatdrop.pricing;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
@Primary
public class FestivalPricingService implements PricingService {

    @Override
    public int priceFor(SeatType type) {
        return switch (type) {
            case REGULAR -> 600;
            case PREMIUM -> 1440;
            case VIP -> 3000;
        };
    }
}