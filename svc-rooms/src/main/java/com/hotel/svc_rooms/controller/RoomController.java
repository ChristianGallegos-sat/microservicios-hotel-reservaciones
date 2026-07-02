package com.hotel.svc_rooms.controller;

import com.hotel.svc_rooms.dto.*;
import com.hotel.svc_rooms.service.RoomService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller for room management.
 * No try/catch blocks — all exceptions are handled by GlobalExceptionHandler.
 */
@RestController
@RequestMapping("/api/v1/rooms")
@RequiredArgsConstructor
@Slf4j
public class RoomController {

    private final RoomService roomService;

    /** Lists all rooms in the hotel inventory. */
    @GetMapping
    public ResponseEntity<List<RoomResponseDto>> getAllRooms() {
        return ResponseEntity.ok(roomService.getAllRooms());
    }

    /** Returns a single room by its internal ID. */
    @GetMapping("/{id}")
    public ResponseEntity<RoomResponseDto> getRoomById(@PathVariable Long id) {
        return ResponseEntity.ok(roomService.getRoomById(id));
    }

    /** Registers a new room. Returns 409 if roomNumber already exists. */
    @PostMapping
    public ResponseEntity<RoomResponseDto> createRoom(
            @Valid @RequestBody RoomRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(roomService.createRoom(dto));
    }

    /** Returns availability info for the given room — called by svc-reservations. */
    @GetMapping("/{id}/availability")
    public ResponseEntity<AvailabilityResponseDto> getAvailability(
            @PathVariable Long id) {
        return ResponseEntity.ok(roomService.getAvailability(id));
    }

    /** Patches the number of available rooms. Returns 422 if it violates capacity rules. */
    @PatchMapping("/{id}/availability")
    public ResponseEntity<AvailabilityResponseDto> updateAvailability(
            @PathVariable Long id,
            @Valid @RequestBody UpdateAvailabilityDto dto) {
        return ResponseEntity.ok(roomService.updateAvailability(id, dto));
    }
}
