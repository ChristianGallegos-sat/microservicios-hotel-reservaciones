package com.hotel.svc_reservations.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

/** JPA entity representing a guest's hotel reservation. */
@Entity
@Table(name = "reservations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Foreign key referencing the room in svc-rooms (cross-service reference by ID). */
    @Column(nullable = false)
    private Long roomId;

    @Column(nullable = false)
    private String guestName;

    @Column(nullable = false)
    private String guestEmail;

    @Column(nullable = false)
    private LocalDate checkInDate;

    @Column(nullable = false)
    private LocalDate checkOutDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ReservationStatus status;

    /** Derived automatically from checkInDate and checkOutDate on persist. */
    private Integer totalNights;

    @Column(updatable = false)
    private LocalDateTime createdAt;

    /** Calculates totalNights and sets defaults before first insert. */
    @PrePersist
    void prePersist() {
        createdAt = LocalDateTime.now();
        if (checkInDate != null && checkOutDate != null) {
            totalNights = (int) ChronoUnit.DAYS.between(checkInDate, checkOutDate);
        }
        if (status == null) {
            status = ReservationStatus.ACTIVE;
        }
    }
}
