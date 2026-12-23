package com.sagar.seatdrop.controller;


import com.sagar.seatdrop.event.Event;
import com.sagar.seatdrop.event.EventService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/events")
public class EventController {
    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    @GetMapping
    public List<Event> all(){
        return eventService.all();
    }

    @GetMapping("/{eventId}")
    public Event byId(@PathVariable long eventId){
        return eventService.byId(eventId);
    }
}
