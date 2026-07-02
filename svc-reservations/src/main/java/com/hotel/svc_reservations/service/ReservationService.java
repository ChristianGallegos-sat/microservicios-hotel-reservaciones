package com.hotel.svc_reservations.service;

import com.hotel.svc_reservations.dto.ReservationRequestDto;
import com.hotel.svc_reservations.dto.ReservationResponseDto;

import java.util.List;

/** Contract for all reservation management operations. */
public interface ReservationService {

    /**
     * Creates a reservation after verifying availability in svc-rooms.
     * Returns enriched response with room details from svc-rooms.
     */
    ReservationResponseDto createReservation(ReservationRequestDto dto);

    /** Returns the reservation with enriched room data fetched via RestTemplate. */
    ReservationResponseDto getReservationById(Long id);

    /** Returns all reservations for the given email with enriched room data via WebClient. */
    List<ReservationResponseDto> getReservationsByEmail(String email);

    /** Marks an ACTIVE reservation as COMPLETED. Throws 422 if already COMPLETED/CANCELLED. */
    ReservationResponseDto checkout(Long id);
}
