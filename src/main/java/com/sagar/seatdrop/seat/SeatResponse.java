package com.sagar.seatdrop.seat;
import com.sagar.seatdrop.pricing.SeatType;

public record SeatResponse(String id, SeatType type, SeatStatus Status, int price) {}