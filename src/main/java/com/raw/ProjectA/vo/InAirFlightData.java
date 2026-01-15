package com.raw.ProjectA.vo;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Data
@Getter
@Setter
public class InAirFlightData {

    private UUID flightId;
    private String aircraftId;
    private String longitude;
    private String latitude;
    private String altitude;
    private String speed;
    private String type;
    private String status;
}
