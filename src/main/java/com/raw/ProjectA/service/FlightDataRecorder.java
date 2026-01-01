package com.raw.ProjectA.service;


import com.raw.ProjectA.repository.RecordFlyDataRepository;
import com.raw.ProjectA.vo.InAirFlightData;
import com.raw.ProjectA.vo.GeoData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;

@Service
public class FlightDataRecorder {

    @Autowired
    private MongoTemplate mongoTemplate;
    @Autowired
    private RecordFlyDataRepository recordFlyDataRepository;
    public void record(InAirFlightData inAirFlightData) {

        Query query = new Query(Criteria.where("aircraftId").is(inAirFlightData.getAircraftId()));
        Update update = new Update()
                .setOnInsert("aircraftId", inAirFlightData.getAircraftId())
                .set("speed", inAirFlightData.getSpeed())
                .set("flightId", inAirFlightData.getFlightId())
                .push("geoData", GeoData.builder()
                .latitude(inAirFlightData.getLatitude())
                .longitude(inAirFlightData.getLongitude())
                .altitude(inAirFlightData.getAltitude())
                .build());
        mongoTemplate.upsert(query, update, com.raw.ProjectA.model.FlyData.class);
    }
}
