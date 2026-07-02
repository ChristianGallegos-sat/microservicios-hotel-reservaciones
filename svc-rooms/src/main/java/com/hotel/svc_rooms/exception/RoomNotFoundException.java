package com.hotel.svc_rooms.exception;

/** Thrown when a room with the requested ID does not exist. */
public class RoomNotFoundException extends RuntimeException {
    public RoomNotFoundException(String message) {
        super(message);
    }
}
