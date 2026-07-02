package com.hotel.svc_rooms.dto;

import lombok.*;

/** DTO returned by the availability endpoint — consumed by svc-reservations. */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AvailabilityResponseDto {
    private Long roomId;
    private boolean available;
    private Integer availableRooms;
}
