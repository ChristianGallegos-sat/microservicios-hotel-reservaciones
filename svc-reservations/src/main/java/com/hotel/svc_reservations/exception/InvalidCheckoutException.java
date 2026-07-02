package com.hotel.svc_reservations.exception;

/** Thrown when checkout is attempted on a non-ACTIVE reservation, or dates are invalid. */
public class InvalidCheckoutException extends RuntimeException {
    public InvalidCheckoutException(String message) {
        super(message);
    }
}
