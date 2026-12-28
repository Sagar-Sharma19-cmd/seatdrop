package com.sagar.seatdrop.seat;

import com.sagar.seatdrop.event.EventNotFoundException;
import com.sagar.seatdrop.pricing.SeatType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

// @WebMvcTest: let IntelliJ import it (Alt+Enter). In Boot 4 it lives in
// org.springframework.boot.webmvc.test.autoconfigure

@WebMvcTest(SeatController.class)
class SeatControllerTest {

    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    SeatService seatService;

    @Test
    void holdReturnsHeldSeatAsJson() throws Exception {
        // Arrange
        when(seatService.hold(1L, "V1"))
                .thenReturn(new SeatResponse("V1", SeatType.VIP, SeatStatus.HELD, 3000));

        // Act + Assert
        mockMvc.perform(post("/api/events/1/seats/V1/hold"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("V1"))
                .andExpect(jsonPath("$.status").value("HELD"))
                .andExpect(jsonPath("$.price").value(3000));
    }

    @Test
    void holdOnHeldSeatReturns409() throws Exception {
        when(seatService.hold(1L, "V1"))
                .thenThrow(new SeatNotAvailableException("V1"));

        mockMvc.perform(post("/api/events/1/seats/V1/hold"))
                .andExpect(status().isConflict())
                .andExpect(content().contentType("application/problem+json"))
                .andExpect(jsonPath("$.code").value("SEAT_UNAVAILABLE"));
    }

    @Test
    void holdOnUnknownSeatReturns404() throws Exception {
        when(seatService.hold(1L, "Z9"))
                .thenThrow(new SeatNotFoundException("Z9"));

        mockMvc.perform(post("/api/events/1/seats/Z9/hold"))
                .andExpect(status().isNotFound())
                .andExpect(content().contentType("application/problem+json"))
                .andExpect(jsonPath("$.code").value("SEAT_NOT_FOUND"));
    }

    @Test
    void seatsForUnknownEventReturns404() throws Exception {
        when(seatService.seatsFor(99L))
                .thenThrow(new EventNotFoundException(99L));

        mockMvc.perform(get("/api/events/99/seats"))
                .andExpect(status().isNotFound())
                .andExpect(content().contentType("application/problem+json"))
                .andExpect(jsonPath("$.code").value("EVENT_NOT_FOUND"));
    }

    @Test
    void seatsReturnsList() throws Exception {
        when(seatService.seatsFor(1L)).thenReturn(List.of(
                new SeatResponse("V1", SeatType.VIP, SeatStatus.AVAILABLE, 3000),
                new SeatResponse("V2", SeatType.VIP, SeatStatus.AVAILABLE, 3000)
        ));

        mockMvc.perform(get("/api/events/1/seats"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].id").value("V1"));
    }

    @Test
    void seatsWithInvalidEventIdReturns400() throws Exception {
        mockMvc.perform(get("/api/events/abc/seats"))
                .andExpect(status().isBadRequest());
    }
}