package com.estevamcarnecine.sebastian.booking;

import java.time.LocalDateTime;

// Thrown when there is no slot at the requested time. Becomes 404 Not Found.
public class SlotNotFoundException extends RuntimeException {

    public SlotNotFoundException(LocalDateTime dateTime) {
        super("There is no class slot at " + dateTime + ".");
    }
}