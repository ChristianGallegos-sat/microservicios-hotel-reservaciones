package com.hotel.svc_reservations.client;

import com.hotel.svc_reservations.dto.RoomDto;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

/**
 * HTTP client using WebClient (reactive / non-blocking).
 *
 * Used by:
 *   - createReservation() → getRoomById()  (enrich response after saving)
 *   - getReservationsByEmail() → getRoomById() (enrich each reservation)
 *
 * WebClient is reactive; .block() is used here to bridge to the servlet thread model.
 * In a fully reactive stack, one would chain operators instead of blocking.
 *
 * Both methods are protected by Circuit Breaker and Retry (Resilience4j).
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class RoomsWebClient {

    private final WebClient webClient;

    /**
     * Fetches room details using WebClient.
     * Fallback returns a placeholder DTO so the response is still 200 with partial data.
     */
    @CircuitBreaker(name = "rooms-service", fallbackMethod = "getRoomByIdFallback")
    @Retry(name = "rooms-service")
    public RoomDto getRoomById(Long roomId) {
        log.info("[WebClient] Fetching room details for id={}", roomId);
        return webClient.get()
                .uri("/api/v1/rooms/{id}", roomId)
                .retrieve()
                .bodyToMono(RoomDto.class)
                .block();
    }

    /**
     * Fallback for getRoomById — returns placeholder so reservation info is still returned.
     */
    private RoomDto getRoomByIdFallback(Long roomId, Exception e) {
        log.warn("[WebClient FALLBACK] rooms-service unavailable (room details id={}): {}",
                roomId, e.getMessage());
        return RoomDto.builder()
                .id(roomId)
                .roomNumber("Room information temporarily unavailable")
                .type("N/A")
                .pricePerNight(0.0)
                .build();
    }
}
