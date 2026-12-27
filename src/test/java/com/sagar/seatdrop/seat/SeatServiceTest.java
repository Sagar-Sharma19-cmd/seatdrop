package com.sagar.seatdrop.seat;

import com.sagar.seatdrop.event.Event;
import com.sagar.seatdrop.event.EventService;
import com.sagar.seatdrop.pricing.PricingService;
import com.sagar.seatdrop.pricing.SeatType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import com.sagar.seatdrop.event.EventNotFoundException;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.ArgumentMatchers.any;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SeatServiceTest {

    @Mock SeatRepository seatRepository;
    @Mock PricingService pricingService;
    @Mock EventService eventService;

    SeatService seatService;
    Event event;

    @BeforeEach
    void setUp() {
        // plain `new`: the testability benefit of constructor injection
        seatService = new SeatService(seatRepository, pricingService, eventService);
        event = new Event("Coldplay: Music of the Spheres", "DY Patil Stadium, Mumbai",
                LocalDateTime.of(2027, 1, 18, 19, 30));
    }

    @Test
    void holdMarksAvailableSeatAsHeld() {
        // Arrange
        Seat seat = new Seat(event, "V1", SeatType.VIP);
        when(seatRepository.findByEventIdAndCode(1L, "V1")).thenReturn(Optional.of(seat));
        when(pricingService.priceFor(SeatType.VIP)).thenReturn(3000);

        // Act
        SeatResponse response = seatService.hold(1L, "V1");

        // Assert
        assertThat(response.status()).isEqualTo(SeatStatus.HELD);
        assertThat(response.price()).isEqualTo(3000);
        assertThat(seat.getStatus()).isEqualTo(SeatStatus.HELD);
        verify(eventService).byId(1L);   // the event check really happened
    }
    @Test
    void holdFailsWhenSeatAlreadyHeld(){
        //Arrange
        Seat seat = new Seat(event,"v1",SeatType.VIP);
        seat.hold();

        when(eventService.byId(1L)).thenReturn(event);
        when(seatRepository.findByEventIdAndCode(1L, "V1"))
                .thenReturn(Optional.of(seat));

        // Act & Assert
        assertThatThrownBy(() -> seatService.hold(1L, "V1"))
                .isInstanceOf(SeatNotAvailableException.class);
    }
    @Test
    void holdFailsWhenSeatDoesNotExist() {
        // Arrange
        when(eventService.byId(1L)).thenReturn(event);
        when(seatRepository.findByEventIdAndCode(1L, "V1"))
                .thenReturn(Optional.empty());

        // Act & Assert
        assertThatThrownBy(() -> seatService.hold(1L, "V1"))
                .isInstanceOf(SeatNotFoundException.class);

        verify(pricingService, never()).priceFor(any());
    }
    @Test
    void holdFailsWhenEventDoesNotExist() {
        // Arrange
        when(eventService.byId(99L))
                .thenThrow(new EventNotFoundException(99L));

        // Act & Assert
        assertThatThrownBy(() -> seatService.hold(99L, "V1"))
                .isInstanceOf(EventNotFoundException.class);

        verify(seatRepository, never())
                .findByEventIdAndCode(any(), any());
    }
}