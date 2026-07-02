package com.hotel.svc_reservations.mapper;

import com.hotel.svc_reservations.dto.*;
import com.hotel.svc_reservations.model.Reservation;
import org.springframework.stereotype.Component;

/** Converts between Reservation entity and its DTOs. */
@Component
public class ReservationMapper {

    /** Builds a Reservation entity from the creation request. */
    public Reservation toEntity(ReservationRequestDto dto) {
        return Reservation.builder()
                .roomId(dto.getRoomId())
                .guestName(dto.getGuestName())
                .guestEmail(dto.getGuestEmail())
                .checkInDate(dto.getCheckInDate())
                .checkOutDate(dto.getCheckOutDate())
                .build();
    }

    /** Converts a Reservation entity to a response DTO (no room enrichment). */
    public ReservationResponseDto toResponseDto(Reservation reservation) {
        return ReservationResponseDto.builder()
                .id(reservation.getId())
                .roomId(reservation.getRoomId())
                .guestName(reservation.getGuestName())
                .guestEmail(reservation.getGuestEmail())
                .checkInDate(reservation.getCheckInDate())
                .checkOutDate(reservation.getCheckOutDate())
                .totalNights(reservation.getTotalNights())
                .status(reservation.getStatus())
                .createdAt(reservation.getCreatedAt())
                .build();
    }

    /** Converts a Reservation entity with room data from svc-rooms to an enriched DTO. */
    public ReservationResponseDto toEnrichedResponseDto(Reservation reservation, RoomDto roomDto) {
        ReservationResponseDto dto = toResponseDto(reservation);
        if (roomDto != null) {
            dto.setRoomNumber(roomDto.getRoomNumber());
            dto.setRoomType(roomDto.getType());
            dto.setPricePerNight(roomDto.getPricePerNight());
        }
        return dto;
    }
}
