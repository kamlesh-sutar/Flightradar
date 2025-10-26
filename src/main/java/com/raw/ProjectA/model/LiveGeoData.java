package com.raw.ProjectA.model;

import jakarta.persistence.Id;
import lombok.Builder;
import lombok.Data;
import org.springframework.data.mongodb.core.geo.GeoJsonPoint;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Document(collection = "live_geo_data")
@Data
@Builder
public class LiveGeoData {


    private String aircraftId;
    private GeoJsonPoint location;
    private Instant lastUpdated;
}
