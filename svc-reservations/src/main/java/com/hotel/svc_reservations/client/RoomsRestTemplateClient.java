package com.hotel.svc_reservations.client;

import com.hotel.svc_reservations.dto.RoomAvailabilityDto;
import com.hotel.svc_reservations.dto.RoomDto;
import com.hotel.svc_reservations.exception.ServiceUnavailableException;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

/**
 * HTTP client using RestTemplate (synchronous / blocking).
 *
 * Used by:
 *   - createReservation() → checkAvailability()
 *   - getReservationById() → getRoomById()
 *   - checkout()           → getRoomById()
 *
 * Both methods are protected by Circuit Breaker and Retry (Resilience4j).
 * The Circuit Breaker is outer (order=1) and Retry is inner (order=2),
 * so retries happen first; if all retries fail, the CB records a failure.
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class RoomsRestTemplateClient {

    private final RestTemplate restTemplate;

    @Value("${rooms.service.url}")
    private String roomsServiceUrl;

    /**
     * Checks room availability — called during reservation creation.
     * Fallback throws ServiceUnavailableException → HTTP 503.
     */
    @CircuitBreaker(name = "rooms-service", fallbackMethod = "checkAvailabilityFallback")
    @Retry(name = "rooms-service")
    public RoomAvailabilityDto checkAvailability(Long roomId) {
        log.info("[RestTemplate] Checking availability for room id={}", roomId);
        String url = roomsServiceUrl + "/api/v1/rooms/" + roomId + "/availability";
        return restTemplate.getForObject(url, RoomAvailabilityDto.class);
    }

    /**
     * Fetches room details — used to enrich GET /reservations/{id} and checkout responses.
     * Fallback returns a placeholder DTO → HTTP 200 with partial data.
     */
    @CircuitBreaker(name = "rooms-service", fallbackMethod = "getRoomByIdFallback")
    @Retry(name = "rooms-service")
    public RoomDto getRoomById(Long roomId) {
        log.info("[RestTemplate] Fetching room details for id={}", roomId);
        String url = roomsServiceUrl + "/api/v1/rooms/" + roomId;
        return restTemplate.getForObject(url, RoomDto.class);
    }

    /**
     * Fallback for checkAvailability — svc-rooms unreachable during reservation creation.
     * Throwing here propagates a 503 to the client.
     */
    private RoomAvailabilityDto checkAvailabilityFallback(Long roomId, Exception e) {
        log.warn("[RestTemplate FALLBACK] rooms-service unavailable (availability check room={}): {}",
                roomId, e.getMessage());
        throw new ServiceUnavailableException(
                "Room service is temporarily unavailable. Please try again later.");
    }

    /**
     * Fallback for getRoomById — returns placeholder data so the reservation is still returned.
     */
    private RoomDto getRoomByIdFallback(Long roomId, Exception e) {
        log.warn("[RestTemplate FALLBACK] rooms-service unavailable (room details id={}): {}",
                roomId, e.getMessage());
        return RoomDto.builder()
                .id(roomId)
                .roomNumber("Room information temporarily unavailable")
                .type("N/A")
                .pricePerNight(0.0)
                .build();
    }
}
