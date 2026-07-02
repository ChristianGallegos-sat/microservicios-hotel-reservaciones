package com.hotel.svc_reservations.exception;

import lombok.*;
import java.time.LocalDateTime;

/** Uniform error payload returned for all error responses. */
@Data
@AllArgsConstructor
@Builder
public class ErrorResponse {
    private LocalDateTime timestamp;
    private int status;
    private String error;
    private String message;
    private String path;
}
