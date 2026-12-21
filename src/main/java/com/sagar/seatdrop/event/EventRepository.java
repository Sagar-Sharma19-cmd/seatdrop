package com.sagar.seatdrop.event;
import java.util.List;
import java.util.Optional;


public interface EventRepository {
    List<Event> findAll();
    Optional<Event> findById(long id);
}
