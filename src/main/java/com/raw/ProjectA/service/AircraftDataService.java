package com.raw.ProjectA.service;

import com.raw.ProjectA.vo.InAirFlightData;
import com.raw.ProjectA.vo.GeoData;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class AircraftDataService {

    ExecutorService executor = Executors.newFixedThreadPool(5);
    private static ConcurrentHashMap<String, GeoData> airCraftLiveData = new ConcurrentHashMap<>();

    public void storeCurrentFlightLocation(InAirFlightData inAirFlightData) {

        executor.submit(() -> {
                    airCraftLiveData.put(inAirFlightData.getAircraftId(), GeoData.builder()
                            .longitude(inAirFlightData.getLongitude())
                            .latitude(inAirFlightData.getLatitude())
                            .altitude(inAirFlightData.getAltitude())
                            .build());
        });
    }
}

