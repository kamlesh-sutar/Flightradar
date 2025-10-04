package com.raw.ProjectA.vo;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class FlyData {

    private String aircraftId;
    private String longitude;
    private String latitude;
    private String altitude;
    private String speed;
}
