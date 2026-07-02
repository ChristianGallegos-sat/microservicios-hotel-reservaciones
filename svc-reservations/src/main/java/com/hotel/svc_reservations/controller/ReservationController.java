package com.hotel.svc_reservations.controller;

import com.hotel.svc_reservations.dto.ReservationRequestDto;
import com.hotel.svc_reservations.dto.ReservationResponseDto;
import com.hotel.svc_reservations.service.ReservationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller for reservation management.
 * No try/catch blocks — all exceptions are handled by GlobalExceptionHandler.
 */
@RestController
@RequestMapping("/api/v1/reservations")
@RequiredArgsConstructor
@Slf4j
public class ReservationController {

    private final ReservationService reservationService;

    /** Creates a reservation. Returns 201 with enriched room data on success. */
    @PostMapping
    public ResponseEntity<ReservationResponseDto> createReservation(
            @Valid @RequestBody ReservationRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(reservationService.createReservation(dto));
    }

    /** Returns a reservation with room data enriched via RestTemplate. */
    @GetMapping("/{id}")
    public ResponseEntity<ReservationResponseDto> getReservationById(
            @PathVariable Long id) {
        return ResponseEntity.ok(reservationService.getReservationById(id));
    }

    /** Returns all reservations for a guest email, each enriched via WebClient. */
    @GetMapping("/guest/{email}")
    public ResponseEntity<List<ReservationResponseDto>> getReservationsByEmail(
            @PathVariable String email) {
        return ResponseEntity.ok(reservationService.getReservationsByEmail(email));
    }

    /** Checks out an ACTIVE reservation. Returns 422 if status is not ACTIVE. */
    @PatchMapping("/{id}/checkout")
    public ResponseEntity<ReservationResponseDto> checkout(
            @PathVariable Long id) {
        return ResponseEntity.ok(reservationService.checkout(id));
    }
}
