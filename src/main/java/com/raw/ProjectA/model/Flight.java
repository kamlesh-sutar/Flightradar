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

    private String id;
    private String code;
    private String fromAirport;
    private String toAirport;
    private Instant departureTime;
    private FlightStatus status;
}
