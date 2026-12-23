package com.sagar.seatdrop.seat;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/events/{eventId}/seats")
public class SeatController {

    private final SeatService seatService;

    public SeatController(SeatService seatService) {
        this.seatService = seatService;
    }

    @GetMapping
    public List<SeatResponse> seats(@PathVariable long eventId) {
        return seatService.seatsFor(eventId);
    }
    @PostMapping("/{seatId}/hold")
    public SeatResponse hold(
            @PathVariable long eventId,
            @PathVariable String seatId) {

        return seatService.hold(eventId, seatId);
    }
}