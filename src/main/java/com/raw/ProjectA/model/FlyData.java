package com.raw.ProjectA.model;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;

//
@Document(collection = "fly_data")
@Data
@Builder
public class FlyData {

    private String aircraftId;
    private String longitude;
    private String latitude;
    private String altitude;
    private String speed;

}
