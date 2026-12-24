package com.sagar.seatdrop.seat;

public class SeatNotFoundException extends RuntimeException{
    public SeatNotFoundException(String seatId){
        super("Seat not found: "+seatId);
    }
}
