package com.sagar.seatdrop.event;

import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@Order(1)
public class EventSeeder implements CommandLineRunner {
    private final EventRepository eventRepository;
    public EventSeeder(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }
    @Override
    public void run(String... args) {
        if (eventRepository.count() == 0) {
            Event event = new Event(
                    "Coldplay: Music of the Spheres",
                    "DY Patil Stadium, Mumbai",
                    LocalDateTime.of(2027, 1, 18, 19, 30)
            );
            eventRepository.save(event);
            System.out.println("Coldplay event seeded successfully!");
        }
    }
}