package com.hotel.svc_rooms.model;

import jakarta.persistence.*;
import lombok.*;

/** JPA entity representing a hotel room in the inventory. */
@Entity
@Table(name = "rooms")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Unique identifier displayed to guests (e.g., "101", "203"). */
    @Column(nullable = false, unique = true)
    private String roomNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RoomType type;

    @Column(nullable = false)
    private Double pricePerNight;

    /** Total physical rooms of this type in the hotel. */
    @Column(nullable = false)
    private Integer totalCapacity;

    /** Rooms currently available for booking; must be between 0 and totalCapacity. */
    @Column(nullable = false)
    private Integer availableRooms;

    private Integer floor;

    private String description;
}
