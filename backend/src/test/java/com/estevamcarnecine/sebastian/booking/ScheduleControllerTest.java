package com.estevamcarnecine.sebastian.booking;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

// @WebMvcTest starts only the web layer: this controller, JSON and validation.
// No database and no real service, so the test is fast and checks one thing.
@WebMvcTest(ScheduleController.class)
class ScheduleControllerTest {

    // Sends fake HTTP requests to the controller, without starting a real server.
    @Autowired
    private MockMvc mockMvc;

    // A fake ScheduleService. Each test decides what it returns.
    @MockitoBean
    private ScheduleService scheduleService;

    @Test
    void bookingWithNameAndDateReturns200() throws Exception {
        LocalDateTime slot = LocalDateTime.of(2026, 12, 20, 18, 0);
        ClassSchedule booked = new ClassSchedule(slot, "BOOKED");
        booked.setStudentName("Ana");
        when(scheduleService.bookClass(slot, "Ana")).thenReturn(booked);

        mockMvc.perform(post("/api/schedule/book")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"dateTime": "2026-12-20T18:00:00", "studentName": "Ana"}
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.studentName").value("Ana"));

        verify(scheduleService).bookClass(slot, "Ana");
    }

    @Test
    void bookingWithoutStudentNameReturns400() throws Exception {
        mockMvc.perform(post("/api/schedule/book")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"dateTime": "2026-12-20T18:00:00"}
                                """))
                .andExpect(status().isBadRequest());

        // The request was stopped before the service: nothing was booked.
        verifyNoInteractions(scheduleService);
    }

    @Test
    void bookingWithBlankStudentNameReturns400() throws Exception {
        mockMvc.perform(post("/api/schedule/book")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"dateTime": "2026-12-20T18:00:00", "studentName": "   "}
                                """))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(scheduleService);
    }

    @Test
    void bookingWithoutDateTimeReturns400() throws Exception {
        mockMvc.perform(post("/api/schedule/book")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"studentName": "Ana"}
                                """))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(scheduleService);
    }
}