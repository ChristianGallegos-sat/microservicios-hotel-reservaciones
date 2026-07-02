package com.hotel.svc_reservations.exception;

/** Thrown when a guest already has an ACTIVE reservation for the same room. */
public class DuplicateReservationException extends RuntimeException {
    public DuplicateReservationException(String message) {
        super(message);
    }
}
