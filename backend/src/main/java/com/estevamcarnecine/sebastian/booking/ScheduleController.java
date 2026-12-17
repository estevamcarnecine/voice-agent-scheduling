package com.estevamcarnecine.sebastian.booking;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/schedule")
public class ScheduleController {

    private final ScheduleService scheduleService;

    public ScheduleController(ScheduleService scheduleService) {
        this.scheduleService = scheduleService;
    }

    // POST /api/schedule/book
    // @Valid checks the rules in BookingRequest before this method runs.
    // If a rule fails, Spring answers 400 Bad Request and this method never runs.
    @PostMapping("/book")
    public ResponseEntity<?> bookClass(@Valid @RequestBody BookingRequest request) {
        try {
            ClassSchedule booked = scheduleService.bookClass(request.dateTime(), request.studentName());
            return ResponseEntity.ok(booked);
        } catch (RuntimeException e) {
            // 400 when the slot is taken or doesn't exist. Issues #4 and #7 change this to 404 and 409.
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}