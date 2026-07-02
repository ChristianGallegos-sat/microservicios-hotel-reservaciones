package com.hotel.svc_reservations.dto;

import lombok.*;

/** Maps the response of GET /api/v1/rooms/{id} from svc-rooms. */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RoomDto {
    private Long id;
    private String roomNumber;
    private String type;
    private Double pricePerNight;
    private Integer totalCapacity;
    private Integer availableRooms;
    private Integer floor;
    private String description;
}
