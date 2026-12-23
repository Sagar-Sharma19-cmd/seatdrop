package com.sagar.seatdrop.seat;
import com.sagar.seatdrop.pricing.SeatType;

public class Seat {
    private final String id;
    private final long eventId;
    private final SeatType type;
    private SeatStatus status = SeatStatus.AVAILABLE;

    public Seat(String id, long eventId, SeatType type) {
        this.id = id;
        this.eventId = eventId;
        this.type = type;
    }

    public void book(){
        if(status != SeatStatus.HELD)
            throw  new IllegalStateException("SEAT" +id+ "must be held before booking");
        status = SeatStatus.BOOKED;

    }

    public void release(){
        if(status == SeatStatus.HELD) status = SeatStatus.AVAILABLE;
    }
    public void hold() {
        if (status != SeatStatus.AVAILABLE)
            throw new IllegalStateException("Seat " + id + " is not available (" + status + ")");
        status = SeatStatus.HELD;
    }

    public String getId() {
        return id;
    }

    public long getEventId() {
        return eventId;
    }

    public SeatType getType() {
        return type;
    }

    public SeatStatus getStatus() {
        return status;
    }
}
