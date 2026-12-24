package com.sagar.seatdrop.seat;

public class SeatNotAvailableException extends RuntimeException{
    public SeatNotAvailableException(String seatId){
        super("Seat is not available: " +seatId);
    }
}
