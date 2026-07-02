package com.hotel.svc_rooms.dto;

import com.hotel.svc_rooms.model.RoomType;
import jakarta.validation.constraints.*;
import lombok.*;

/** DTO used when creating a new room. All mandatory fields are validated. */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RoomRequestDto {

    @NotBlank(message = "Room number is required")
    private String roomNumber;

    @NotNull(message = "Room type is required")
    private RoomType type;

    @NotNull(message = "Price per night is required")
    @Min(value = 0, message = "Price per night must be non-negative")
    private Double pricePerNight;

    @NotNull(message = "Total capacity is required")
    @Min(value = 1, message = "Total capacity must be at least 1")
    private Integer totalCapacity;

    @NotNull(message = "Available rooms is required")
    @Min(value = 0, message = "Available rooms must be non-negative")
    private Integer availableRooms;

    private Integer floor;

    private String description;
}
