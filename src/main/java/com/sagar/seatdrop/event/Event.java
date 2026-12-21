package com.sagar.seatdrop.event;
import java.time.LocalDateTime;

public record  Event(long id,String name, String venue, LocalDateTime startAt){}

