package com.hotel.svc_reservations.repository;

import com.hotel.svc_reservations.model.Reservation;
import com.hotel.svc_reservations.model.ReservationStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/** Data access layer for Reservation entities. */
public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    /** Returns all reservations made by a guest, ordered by creation. */
    List<Reservation> findByGuestEmail(String guestEmail);

    /** Used to detect duplicate active reservations for the same guest + room. */
    boolean existsByRoomIdAndGuestEmailAndStatus(
            Long roomId, String guestEmail, ReservationStatus status);
}
