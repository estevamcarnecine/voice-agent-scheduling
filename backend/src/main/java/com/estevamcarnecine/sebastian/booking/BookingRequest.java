package com.estevamcarnecine.sebastian.booking;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

// JSON body of POST /api/schedule/book.
// A record is a short, immutable class: Java writes the constructor, the getters
// (dateTime() and studentName()), equals, hashCode and toString for you.
public record BookingRequest(

        @NotNull(message = "dateTime is required")
        LocalDateTime dateTime,

        @NotBlank(message = "studentName is required")
        String studentName
) {
}