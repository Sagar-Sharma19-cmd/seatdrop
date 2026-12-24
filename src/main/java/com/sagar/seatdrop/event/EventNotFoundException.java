package com.sagar.seatdrop.event;

public class EventNotFoundException extends RuntimeException {
    public EventNotFoundException(long eventId) {
        super("Event not found: " + eventId);

    }
}
