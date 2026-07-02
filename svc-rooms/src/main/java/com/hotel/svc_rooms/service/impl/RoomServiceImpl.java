package com.hotel.svc_rooms.service.impl;

import com.hotel.svc_rooms.dto.*;
import com.hotel.svc_rooms.exception.*;
import com.hotel.svc_rooms.mapper.RoomMapper;
import com.hotel.svc_rooms.model.Room;
import com.hotel.svc_rooms.repository.RoomRepository;
import com.hotel.svc_rooms.service.RoomService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/** Business logic for room inventory management. */
@Service
@RequiredArgsConstructor
@Slf4j
public class RoomServiceImpl implements RoomService {

    private final RoomRepository roomRepository;
    private final RoomMapper roomMapper;

    @Override
    public List<RoomResponseDto> getAllRooms() {
        log.info("Retrieving all rooms");
        return roomRepository.findAll().stream()
                .map(roomMapper::toResponseDto)
                .toList();
    }

    @Override
    public RoomResponseDto getRoomById(Long id) {
        log.info("Retrieving room id={}", id);
        return roomMapper.toResponseDto(findOrThrow(id));
    }

    @Override
    @Transactional
    public RoomResponseDto createRoom(RoomRequestDto dto) {
        log.info("Creating room roomNumber={}", dto.getRoomNumber());

        if (roomRepository.existsByRoomNumber(dto.getRoomNumber())) {
            throw new RoomNumberAlreadyExistsException(
                    "Room number already exists: " + dto.getRoomNumber());
        }

        if (dto.getAvailableRooms() > dto.getTotalCapacity()) {
            throw new InvalidAvailabilityException(
                    "Available rooms (" + dto.getAvailableRooms()
                    + ") cannot exceed total capacity (" + dto.getTotalCapacity() + ")");
        }

        Room saved = roomRepository.save(roomMapper.toEntity(dto));
        log.info("Room created id={}", saved.getId());
        return roomMapper.toResponseDto(saved);
    }

    @Override
    public AvailabilityResponseDto getAvailability(Long id) {
        log.info("Checking availability for room id={}", id);
        return roomMapper.toAvailabilityDto(findOrThrow(id));
    }

    @Override
    @Transactional
    public AvailabilityResponseDto updateAvailability(Long id, UpdateAvailabilityDto dto) {
        log.info("Updating availability for room id={} -> availableRooms={}", id, dto.getAvailableRooms());
        Room room = findOrThrow(id);

        if (dto.getAvailableRooms() > room.getTotalCapacity()) {
            throw new InvalidAvailabilityException(
                    "Available rooms (" + dto.getAvailableRooms()
                    + ") cannot exceed total capacity (" + room.getTotalCapacity() + ")");
        }

        room.setAvailableRooms(dto.getAvailableRooms());
        Room saved = roomRepository.save(room);
        log.info("Availability updated for room id={}", saved.getId());
        return roomMapper.toAvailabilityDto(saved);
    }

    private Room findOrThrow(Long id) {
        return roomRepository.findById(id)
                .orElseThrow(() -> new RoomNotFoundException("Room not found with id: " + id));
    }
}
