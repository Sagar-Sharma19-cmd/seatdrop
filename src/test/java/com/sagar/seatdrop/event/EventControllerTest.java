package com.sagar.seatdrop.event;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(EventController.class)
class EventControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private EventService eventService;
    @Test
    void createReturns201() throws Exception {
        EventResponse response = new EventResponse(
                1L,
                "Java Conference",
                "Bangalore",
                java.time.LocalDateTime.of(2030, 6, 20, 10, 0)
        );
        when(eventService.create(any())).thenReturn(response);
        mockMvc.perform(post("/api/events")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "name": "Java Conference",
                                    "venue": "Bangalore",
                                    "startAt": "2030-06-20T10:00:00"
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Java Conference"));
    }

    @Test
    void createWithBlankNameReturns400() throws Exception {
        mockMvc.perform(post("/api/events")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "name": "",
                                    "venue": "Bangalore",
                                    "startAt": "2030-06-20T10:00:00"
                                }
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("VALIDATION_FAILED"))
                .andExpect(jsonPath("$.errors.name").exists());

        verify(eventService, never()).create(any());
    }

    @Test
    void createReturns409WhenDuplicate() throws Exception {
        when(eventService.create(any()))
                .thenThrow(new DataIntegrityViolationException("dup"));
        mockMvc.perform(post("/api/events")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                            {
                                "name": "Java Conference",
                                "venue": "Bangalore",
                                "startAt": "2030-06-20T10:00:00"
                            }
                            """))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.code").value("DUPLICATE_RESOURCE"));
    }

    @Test
    void unexpectedErrorReturns500WithoutLeakingDetails() throws Exception {
        when(eventService.create(any()))
                .thenThrow(new RuntimeException("SELECT * FROM secret_table"));
        mockMvc.perform(post("/api/events")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                            {
                                "name": "Java Conference",
                                "venue": "Bangalore",
                                "startAt": "2030-06-20T10:00:00"
                            }
                            """))
                .andExpect(status().isInternalServerError())
                .andExpect(jsonPath("$.code").value("INTERNAL_ERROR"))
                .andExpect(content().string(not(containsString("secret_table"))));
    }
    @Test
    void createWithoutBodyReturns400() throws Exception {
        mockMvc.perform(post("/api/events")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest());
    }
    @Test
    void createWithMalformedJsonReturns400() throws Exception {
        mockMvc.perform(post("/api/events")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\" = \"x\"}"))
                .andExpect(status().isBadRequest());
    }

}