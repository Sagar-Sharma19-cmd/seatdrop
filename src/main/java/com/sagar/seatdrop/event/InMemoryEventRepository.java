package com.sagar.seatdrop.event;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemoryEventRepository implements EventRepository {

    private final ConcurrentHashMap<Long, Event> events = new ConcurrentHashMap<>();

    public InMemoryEventRepository() {
        Event event = new Event(
                1L,
                "Coldplay: Music of the Spheres",
                "DY Patil Stadium, Mumbai",
                LocalDateTime.of(2027, 1, 18, 19, 30)
        );

        events.put(event.id(), event);
    }

    @Override
    public List<Event> findAll() {
        return List.copyOf(events.values());
    }

    @Override
    public Optional<Event> findById(long id) {
        return Optional.ofNullable(events.get(id));
    }
}
