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
    // Errors (404, 409) are turned into responses by ApiExceptionHandler, not here.
    @PostMapping("/book")
    public ResponseEntity<ClassSchedule> bookClass(@Valid @RequestBody BookingRequest request) {
        ClassSchedule booked = scheduleService.bookClass(request.dateTime(), request.studentName());
        return ResponseEntity.ok(booked);
    }
}