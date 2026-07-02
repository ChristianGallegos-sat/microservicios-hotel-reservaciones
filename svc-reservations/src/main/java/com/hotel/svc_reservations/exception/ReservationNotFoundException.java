package com.hotel.svc_reservations.exception;

/** Thrown when a reservation with the requested ID does not exist. */
public class ReservationNotFoundException extends RuntimeException {
    public ReservationNotFoundException(String message) {
        super(message);
    }
}
