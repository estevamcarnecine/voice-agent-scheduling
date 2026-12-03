package com.estevamcarnecine.sebastian.booking;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/schedule")
public class ScheduleController {

    private final ScheduleService scheduleService;

    public ScheduleController(ScheduleService scheduleService) {
        this.scheduleService = scheduleService;
    }

    // JSON body of the booking request. In M1 this becomes a Java record with validation.
    public static class BookingRequest {
        private LocalDateTime dateTime;
        private String studentName;

        public LocalDateTime getDateTime() {
            return dateTime;
        }

        public void setDateTime(LocalDateTime dateTime) {
            this.dateTime = dateTime;
        }

        public String getStudentName() {
            return studentName;
        }

        public void setStudentName(String studentName) {
            this.studentName = studentName;
        }
    }

    // POST /api/schedule/book
    @PostMapping("/book")
    public ResponseEntity<?> bookClass(@RequestBody BookingRequest request) {
        try {
            ClassSchedule booked = scheduleService.bookClass(request.getDateTime(), request.getStudentName());
            return ResponseEntity.ok(booked);
        } catch (RuntimeException e) {
            // 400 Bad Request when the slot is taken. In M1 this becomes 409 Conflict with a proper error body.
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}