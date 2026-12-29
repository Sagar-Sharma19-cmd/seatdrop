package com.sagar.seatdrop.event;


import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/events")
public class EventController {
    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    @GetMapping
    public List<EventResponse> all() {
        return eventService.all();
    }

    @GetMapping("/{eventId}")
    public EventResponse byId(@PathVariable long eventId) {
        return eventService.getById(eventId);
    }

    @PostMapping
    public ResponseEntity<EventResponse> create(
            @Valid @RequestBody CreateEventRequest req) {

        EventResponse response = eventService.create(req);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
