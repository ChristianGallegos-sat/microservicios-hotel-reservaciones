package com.hotel.svc_reservations.dto;

import com.hotel.svc_reservations.model.ReservationStatus;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Enriched response DTO — includes core reservation data plus room details
 * fetched from svc-rooms via RestTemplate / WebClient.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReservationResponseDto {
    private Long id;
    private Long roomId;
    private String guestName;
    private String guestEmail;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private Integer totalNights;
    private ReservationStatus status;
    private LocalDateTime createdAt;

    // Enriched fields fetched from svc-rooms
    private String roomNumber;
    private String roomType;
    private Double pricePerNight;
}
