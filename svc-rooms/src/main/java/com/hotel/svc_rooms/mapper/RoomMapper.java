package com.hotel.svc_rooms.mapper;

import com.hotel.svc_rooms.dto.*;
import com.hotel.svc_rooms.model.Room;
import org.springframework.stereotype.Component;

/** Converts between Room entity and its DTOs. Keeps JPA entities out of the API layer. */
@Component
public class RoomMapper {

    /** Builds a Room entity from a creation request. */
    public Room toEntity(RoomRequestDto dto) {
        return Room.builder()
                .roomNumber(dto.getRoomNumber())
                .type(dto.getType())
                .pricePerNight(dto.getPricePerNight())
                .totalCapacity(dto.getTotalCapacity())
                .availableRooms(dto.getAvailableRooms())
                .floor(dto.getFloor())
                .description(dto.getDescription())
                .build();
    }

    /** Converts a Room entity to the standard response DTO. */
    public RoomResponseDto toResponseDto(Room room) {
        return RoomResponseDto.builder()
                .id(room.getId())
                .roomNumber(room.getRoomNumber())
                .type(room.getType())
                .pricePerNight(room.getPricePerNight())
                .totalCapacity(room.getTotalCapacity())
                .availableRooms(room.getAvailableRooms())
                .floor(room.getFloor())
                .description(room.getDescription())
                .build();
    }

    /** Converts a Room entity to the availability DTO consumed by svc-reservations. */
    public AvailabilityResponseDto toAvailabilityDto(Room room) {
        return AvailabilityResponseDto.builder()
                .roomId(room.getId())
                .available(room.getAvailableRooms() > 0)
                .availableRooms(room.getAvailableRooms())
                .build();
    }
}
