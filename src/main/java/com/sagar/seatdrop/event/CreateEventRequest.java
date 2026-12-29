package com.sagar.seatdrop.event;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record CreateEventRequest(
        @NotBlank String name,
        @NotBlank String venue,
        @NotNull @Future LocalDateTime startAt
) {}
