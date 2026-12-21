package com.sagar.seatdrop.seat;
import java.util.*;



public interface SeatRepository {
    List<Seat> findByEventId(long eventId);
    Optional<Seat> findById(long eventId,String seatid);
}
