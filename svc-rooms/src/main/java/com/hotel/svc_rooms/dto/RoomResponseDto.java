package com.hotel.svc_rooms.dto;

import com.hotel.svc_rooms.model.RoomType;
import lombok.*;

/** DTO returned in GET responses for room data. Never exposes the JPA entity directly. */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RoomResponseDto {
    private Long id;
    private String roomNumber;
    private RoomType type;
    private Double pricePerNight;
    private Integer totalCapacity;
    private Integer availableRooms;
    private Integer floor;
    private String description;
}
