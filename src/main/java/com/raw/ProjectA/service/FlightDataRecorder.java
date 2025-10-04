package com.raw.ProjectA.service;


import com.raw.ProjectA.repository.RecordFlyDataRepository;
import com.raw.ProjectA.vo.FlyData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import static org.springframework.data.mongodb.core.aggregation.MergeOperation.UniqueMergeId.id;

@Service
public class FlightDataRecorder {

    @Autowired
    private RecordFlyDataRepository recordFlyDataRepository;
    public void record(FlyData flyData) {
        recordFlyDataRepository.save(com.raw.ProjectA.model.FlyData.builder()
                .aircraftId(flyData.getAircraftId())
                .longitude(flyData.getLongitude())
                .latitude(flyData.getLatitude())
                .altitude(flyData.getAltitude())
                .speed(flyData.getSpeed())
                .build());
    }
}
