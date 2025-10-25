package com.raw.ProjectA.vo;

import com.raw.ProjectA.vo.enums.FlightStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.UUID;

/**
 * Value Object for Flight payloads (request/response).
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FlightVo {

    private UUID uuid;

    private String flightId;
    private String fromAirport;
    private String toAirport;
    private String aircraftId;

    /**
     * UTC departure time
     */
    private Instant departureTime;

    private boolean isActive;
    private boolean isCompleted;

    private FlightStatus status;
}
