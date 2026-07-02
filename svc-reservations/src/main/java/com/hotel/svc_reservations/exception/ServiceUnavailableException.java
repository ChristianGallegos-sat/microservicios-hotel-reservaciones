package com.hotel.svc_reservations.exception;

/** Thrown by Resilience4j fallbacks when svc-rooms is unreachable. Results in 503. */
public class ServiceUnavailableException extends RuntimeException {
    public ServiceUnavailableException(String message) {
        super(message);
    }
}
