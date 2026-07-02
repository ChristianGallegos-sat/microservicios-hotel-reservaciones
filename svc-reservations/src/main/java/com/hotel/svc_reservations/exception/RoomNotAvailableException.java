package com.hotel.svc_reservations.exception;

/** Thrown when svc-rooms reports that the requested room has no availability. */
public class RoomNotAvailableException extends RuntimeException {
    public RoomNotAvailableException(String message) {
        super(message);
    }
}
