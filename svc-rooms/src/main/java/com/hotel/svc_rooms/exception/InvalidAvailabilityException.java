package com.hotel.svc_rooms.exception;

/** Thrown when availableRooms violates business constraints (negative or exceeds capacity). */
public class InvalidAvailabilityException extends RuntimeException {
    public InvalidAvailabilityException(String message) {
        super(message);
    }
}
