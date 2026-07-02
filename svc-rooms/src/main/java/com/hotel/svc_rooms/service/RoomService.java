package com.hotel.svc_rooms.service;

import com.hotel.svc_rooms.dto.*;
import java.util.List;

/** Contract for all room management operations. */
public interface RoomService {

    /** Returns all registered rooms. */
    List<RoomResponseDto> getAllRooms();

    /** Returns the room with the given ID or throws RoomNotFoundException. */
    RoomResponseDto getRoomById(Long id);

    /** Registers a new room. Throws 409 if roomNumber already exists. */
    RoomResponseDto createRoom(RoomRequestDto dto);

    /** Returns the current availability status of a room. */
    AvailabilityResponseDto getAvailability(Long id);

    /** Updates the number of available rooms. Validates against capacity constraints. */
    AvailabilityResponseDto updateAvailability(Long id, UpdateAvailabilityDto dto);
}
