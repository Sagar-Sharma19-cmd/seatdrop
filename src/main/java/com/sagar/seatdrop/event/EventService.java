package com.sagar.seatdrop.event;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EventService {
    private final EventRepository eventRepository;

    public EventService(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }
    @Transactional(readOnly = true)
    public List<EventResponse> all() {
        return eventRepository.findAll()
                .stream()
                .map(EventResponse::from)
                .toList();
    }

    public  Event byId(long id){
        return eventRepository.findById(id)
                .orElseThrow(()-> new EventNotFoundException(id));
    }
    @Transactional(readOnly = true)
    public EventResponse getById(long id) {
        return EventResponse.from(byId(id));
    }
    @Transactional
    public EventResponse create(CreateEventRequest req) {
        Event event = new Event(
                req.name(),
                req.venue(),
                req.startAt()
        );
        Event savedEvent = eventRepository.save(event);
        return EventResponse.from(savedEvent);
    }
}
