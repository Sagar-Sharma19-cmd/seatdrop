package com.sagar.seatdrop.event;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "events")
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String venue;

    @Column(name = "start_at", nullable = false)
    private LocalDateTime startAt;

    protected Event() {
        // Required by JPA
    }

    public Event(String name, String venue, LocalDateTime startAt) {
        this.name = name;
        this.venue = venue;
        this.startAt = startAt;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getVenue() {
        return venue;
    }

    public LocalDateTime getStartAt() {
        return startAt;
    }
}