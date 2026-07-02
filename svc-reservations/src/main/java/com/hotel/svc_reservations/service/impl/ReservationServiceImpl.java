package com.hotel.svc_reservations.service.impl;

import com.hotel.svc_reservations.client.RoomsRestTemplateClient;
import com.hotel.svc_reservations.client.RoomsWebClient;
import com.hotel.svc_reservations.dto.*;
import com.hotel.svc_reservations.exception.*;
import com.hotel.svc_reservations.mapper.ReservationMapper;
import com.hotel.svc_reservations.model.Reservation;
import com.hotel.svc_reservations.model.ReservationStatus;
import com.hotel.svc_reservations.repository.ReservationRepository;
import com.hotel.svc_reservations.service.ReservationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/** Business logic for hotel reservations. Calls svc-rooms for availability and room details. */
@Service
@RequiredArgsConstructor
@Slf4j
public class ReservationServiceImpl implements ReservationService {

    private final ReservationRepository reservationRepository;
    private final ReservationMapper reservationMapper;
    private final RoomsRestTemplateClient restTemplateClient;
    private final RoomsWebClient webClient;

    /**
     * Flow:
     *  1. Validate dates
     *  2. Check room availability via RestTemplate → Circuit Breaker → Retry
     *  3. Check for duplicate active reservation
     *  4. Persist reservation
     *  5. Enrich response with room details via WebClient → Circuit Breaker → Retry
     */
    @Override
    @Transactional
    public ReservationResponseDto createReservation(ReservationRequestDto dto) {
        log.info("Creating reservation: guest={} room={}", dto.getGuestEmail(), dto.getRoomId());

        if (!dto.getCheckOutDate().isAfter(dto.getCheckInDate())) {
            throw new InvalidCheckoutException(
                    "Check-out date must be after check-in date");
        }

        // RestTemplate call — protected by CB + Retry; fallback throws 503
        RoomAvailabilityDto availability = restTemplateClient.checkAvailability(dto.getRoomId());
        if (!availability.isAvailable()) {
            throw new RoomNotAvailableException("Room is not available");
        }

        if (reservationRepository.existsByRoomIdAndGuestEmailAndStatus(
                dto.getRoomId(), dto.getGuestEmail(), ReservationStatus.ACTIVE)) {
            throw new DuplicateReservationException(
                    "Guest already has an active reservation for room " + dto.getRoomId());
        }

        Reservation saved = reservationRepository.save(reservationMapper.toEntity(dto));
        log.info("Reservation saved id={}", saved.getId());

        // WebClient call — protected by CB + Retry; fallback returns placeholder DTO
        RoomDto roomDto = webClient.getRoomById(dto.getRoomId());
        return reservationMapper.toEnrichedResponseDto(saved, roomDto);
    }

    /**
     * Fetches the reservation and enriches it with room details via RestTemplate.
     */
    @Override
    public ReservationResponseDto getReservationById(Long id) {
        log.info("Fetching reservation id={}", id);
        Reservation reservation = findOrThrow(id);

        // RestTemplate call — protected by CB + Retry; fallback returns placeholder DTO
        RoomDto roomDto = restTemplateClient.getRoomById(reservation.getRoomId());
        return reservationMapper.toEnrichedResponseDto(reservation, roomDto);
    }

    /**
     * Returns all reservations for a guest, each enriched with room details via WebClient.
     */
    @Override
    public List<ReservationResponseDto> getReservationsByEmail(String email) {
        log.info("Fetching reservations for email={}", email);
        return reservationRepository.findByGuestEmail(email).stream()
                .map(reservation -> {
                    // WebClient call — protected by CB + Retry; fallback returns placeholder DTO
                    RoomDto roomDto = webClient.getRoomById(reservation.getRoomId());
                    return reservationMapper.toEnrichedResponseDto(reservation, roomDto);
                })
                .toList();
    }

    /**
     * Marks the reservation as COMPLETED. Only ACTIVE reservations can be checked out.
     */
    @Override
    @Transactional
    public ReservationResponseDto checkout(Long id) {
        log.info("Processing checkout for reservation id={}", id);
        Reservation reservation = findOrThrow(id);

        if (reservation.getStatus() != ReservationStatus.ACTIVE) {
            throw new InvalidCheckoutException(
                    "Cannot checkout reservation with status: " + reservation.getStatus());
        }

        reservation.setStatus(ReservationStatus.COMPLETED);
        Reservation saved = reservationRepository.save(reservation);
        log.info("Checkout completed for reservation id={}", id);

        // RestTemplate call — protected by CB + Retry; fallback returns placeholder DTO
        RoomDto roomDto = restTemplateClient.getRoomById(reservation.getRoomId());
        return reservationMapper.toEnrichedResponseDto(saved, roomDto);
    }

    private Reservation findOrThrow(Long id) {
        return reservationRepository.findById(id)
                .orElseThrow(() -> new ReservationNotFoundException(
                        "Reservation not found with id: " + id));
    }
}
