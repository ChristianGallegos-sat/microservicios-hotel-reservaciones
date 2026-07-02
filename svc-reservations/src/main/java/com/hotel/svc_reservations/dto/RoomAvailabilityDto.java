package com.hotel.svc_reservations.dto;

import lombok.*;

/** Maps the response of GET /api/v1/rooms/{id}/availability from svc-rooms. */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RoomAvailabilityDto {
    private Long roomId;
    private boolean available;
    private Integer availableRooms;
}
