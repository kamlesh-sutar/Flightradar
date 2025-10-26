package com.raw.ProjectA.model;

import com.raw.ProjectA.vo.enums.FlightStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "flights")
public class Flight {

    @Id
    @Builder.Default
    private UUID uuid = UUID.randomUUID();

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
