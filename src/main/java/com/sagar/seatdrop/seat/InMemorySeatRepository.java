package com.sagar.seatdrop.seat;

import com.sagar.seatdrop.pricing.SeatType;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemorySeatRepository implements SeatRepository {

    private final Map<Long, List<Seat>> seatsByEvent = new ConcurrentHashMap<>();

    public InMemorySeatRepository() {
        List<Seat> seats = new ArrayList<>();
        for (int i = 1; i <= 5; i++)  seats.add(new Seat("V" + i, 1L, SeatType.VIP));
        for (int i = 1; i <= 5; i++)  seats.add(new Seat("P" + i, 1L, SeatType.PREMIUM));
        for (int i = 1; i <= 10; i++) seats.add(new Seat("R" + i, 1L, SeatType.REGULAR));
        seatsByEvent.put(1L, seats);
    }

    @Override
    public List<Seat> findByEventId(long eventId) {
        return seatsByEvent.getOrDefault(eventId, List.of());
    }

    @Override
    public Optional<Seat> findById(long eventId, String seatId) {
        return findByEventId(eventId).stream()
                .filter(s -> s.getId().equals(seatId))
                .findFirst();
    }
}