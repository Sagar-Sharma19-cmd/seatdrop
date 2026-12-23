package com.sagar.seatdrop.seat;
import com.sagar.seatdrop.pricing.PricingService;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class SeatService {
    private  final SeatRepository seatRepository;
    private  final PricingService pricingService;

    public SeatService(SeatRepository seatRepository, PricingService pricingService) {
        this.seatRepository = seatRepository;
        this.pricingService = pricingService;
    }

    public List<SeatResponse> seatsFor(long eventId){
        return  seatRepository.findByEventId(eventId).stream()
                .map(this::toResponse)
                .toList();
    }
    public SeatResponse hold(long eventId, String seatId){
        Seat seat = seatRepository.findById(eventId, seatId)
                .orElseThrow(() -> new IllegalArgumentException("Seat" + seatId + "not found for event" + eventId));
        seat.hold();
        return toResponse(seat);
    }
    private SeatResponse toResponse(Seat seat){
        return new SeatResponse(
                seat.getId(),
                seat.getType(),
                seat.getStatus(),
                pricingService.priceFor(seat.getType())
        );
    }
}
