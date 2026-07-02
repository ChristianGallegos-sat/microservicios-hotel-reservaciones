package com.hotel.svc_rooms.exception;

/** Thrown when attempting to create a room whose number is already registered. */
public class RoomNumberAlreadyExistsException extends RuntimeException {
    public RoomNumberAlreadyExistsException(String message) {
        super(message);
    }
}
