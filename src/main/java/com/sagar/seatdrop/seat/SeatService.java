package com.sagar.seatdrop.seat;
import com.sagar.seatdrop.event.EventService;
import com.sagar.seatdrop.pricing.PricingService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Service
public class SeatService {
    private  final SeatRepository seatRepository;
    private  final PricingService pricingService;
    private  final EventService eventService;

    public SeatService(SeatRepository seatRepository, @Qualifier("festivalPricingService") PricingService pricingService, EventService eventService) {
        this.seatRepository = seatRepository;
        this.pricingService = pricingService;
        this.eventService = eventService;
    }
    @Transactional(readOnly = true)
    public List<SeatResponse> seatsFor(long eventId) {
        eventService.byId(eventId);
        return seatRepository.findByEventIdOrderByIdAsc(eventId)
                .stream()
                .map(this::toResponse)
                .toList();
    }
    @Transactional
    public SeatResponse hold(long eventId, String seatId) {
        eventService.byId(eventId);
        Seat seat = seatRepository.findByEventIdAndCode(eventId, seatId)
                .orElseThrow(() -> new SeatNotFoundException(seatId));
        seat.hold();
        return toResponse(seat);
    }

    private SeatResponse toResponse(Seat seat){
        return new SeatResponse(
                seat.getCode(),
                seat.getType(),
                seat.getStatus(),
                pricingService.priceFor(seat.getType())
        );
    }
}
