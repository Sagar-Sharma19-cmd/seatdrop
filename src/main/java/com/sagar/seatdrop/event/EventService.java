package com.sagar.seatdrop.event;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventService {
    private final EventRepository eventRepository;

    public EventService(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }
    public List<Event> all(){
        return  eventRepository.findAll();
    }

    public  Event byId(long id){
        return eventRepository.findById(id)
                .orElseThrow(()-> new IllegalArgumentException("Event Not Found : " + id));
    }
}
