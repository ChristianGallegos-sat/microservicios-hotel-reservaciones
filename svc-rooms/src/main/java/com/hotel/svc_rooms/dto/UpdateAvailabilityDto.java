package com.hotel.svc_rooms.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;

/** DTO for PATCH /rooms/{id}/availability requests. */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateAvailabilityDto {

    @NotNull(message = "Available rooms is required")
    @Min(value = 0, message = "Available rooms must be non-negative")
    private Integer availableRooms;
}
