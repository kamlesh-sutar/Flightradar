package com.raw.ProjectA.model;

import com.raw.ProjectA.vo.GeoData;
import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

//
@Document(collection = "fly_data")
@Data
@Builder
public class FlyData {

    private String aircraftId;
    private List<GeoData> geoData;
    private String speed;

}
