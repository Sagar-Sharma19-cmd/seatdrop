package com.sagar.seatdrop.event;

import java.time.LocalDateTime;

public record EventResponse(
        Long id,
        String name,
        String venue,
        LocalDateTime startAt
) {
    public static EventResponse from(Event e) {
        return new EventResponse(
                e.getId(),
                e.getName(),
                e.getVenue(),
                e.getStartAt()
        );
    }
}