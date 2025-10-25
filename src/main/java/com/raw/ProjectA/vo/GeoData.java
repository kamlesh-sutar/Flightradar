package com.raw.ProjectA.vo;

import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
@Builder
public class GeoData {

    private String longitude;
    private String latitude;
    private String altitude;
}
