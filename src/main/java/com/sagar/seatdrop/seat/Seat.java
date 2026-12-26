package com.sagar.seatdrop.seat;

import com.sagar.seatdrop.event.Event;
import com.sagar.seatdrop.pricing.SeatType;
import jakarta.persistence.*;

@Entity
@Table(name = "seats",
        uniqueConstraints = @UniqueConstraint(columnNames = {"event_id", "code"}))
public class Seat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String code;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "event_id")
    private Event event;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SeatType type;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SeatStatus status;

    @Version
    private Long version;
    protected Seat() {
        // required by JPA
    }

    public Seat(Event event, String code, SeatType type) {
        this.event = event;
        this.code = code;
        this.type = type;
        this.status = SeatStatus.AVAILABLE;
    }
    public void hold() {
        if (this.status != SeatStatus.AVAILABLE) {
            throw new SeatNotAvailableException(this.code);
        }
        this.status = SeatStatus.HELD;
    }

    // hold(), book(), release(): keep yours, but use `code` in the exception messages

    public Long getId() { return id; }
    public String getCode() { return code; }
    public Event getEvent() { return event; }
    public SeatType getType() { return type; }
    public SeatStatus getStatus() { return status; }
}