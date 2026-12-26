package com.sagar.seatdrop.seat;

import com.sagar.seatdrop.event.Event;
import com.sagar.seatdrop.event.EventRepository;
import com.sagar.seatdrop.pricing.SeatType;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@Order(2)
public class SeatSeeder implements CommandLineRunner {

    private final SeatRepository seatRepository;
    private final EventRepository eventRepository;

    public SeatSeeder(
            SeatRepository seatRepository,
            EventRepository eventRepository) {

        this.seatRepository = seatRepository;
        this.eventRepository = eventRepository;
    }

    @Override
    public void run(String... args) {
        if (seatRepository.count() == 0) {
            Event event = eventRepository.findAll().get(0);
            List<Seat> seats = new ArrayList<>();
            // 5 VIP seats
            for (int i = 1; i <= 5; i++) {
                seats.add(new Seat(event, "V" + i, SeatType.VIP));
            }
            // 5 PREMIUM seats
            for (int i = 1; i <= 5; i++) {
                seats.add(new Seat(event, "P" + i, SeatType.PREMIUM));
            }
            // 10 REGULAR seats
            for (int i = 1; i <= 10; i++) {
                seats.add(new Seat(event, "R" + i, SeatType.REGULAR));
            }
            seatRepository.saveAll(seats);
            System.out.println("20 seats seeded successfully!");
        }
    }
}