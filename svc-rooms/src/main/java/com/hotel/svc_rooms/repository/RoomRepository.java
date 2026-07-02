package com.hotel.svc_rooms.repository;

import com.hotel.svc_rooms.model.Room;
import org.springframework.data.jpa.repository.JpaRepository;

/** Data access layer for Room entities. */
public interface RoomRepository extends JpaRepository<Room, Long> {

    /** Returns true if a room with the given number already exists. */
    boolean existsByRoomNumber(String roomNumber);
}
