package com.estevamcarnecine.sebastian.booking;

import java.time.LocalDateTime;

// Thrown when the slot exists but someone already booked it. Becomes 409 Conflict.
public class SlotAlreadyBookedException extends RuntimeException {

    public SlotAlreadyBookedException(LocalDateTime dateTime) {
        super("The slot at " + dateTime + " is already booked.");
    }
}