package com.raw.ProjectA.service;

import com.raw.ProjectA.model.LiveGeoData;
import com.raw.ProjectA.repository.LiveGeoDataReposiitory;
import com.raw.ProjectA.vo.InAirFlightData;
import com.raw.ProjectA.vo.GeoData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.geo.GeoJsonPoint;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Service
public class AircraftDataService {

    @Autowired
    private LiveGeoDataReposiitory liveGeoDataReposiitory;

    @Autowired
    private MongoTemplate mongoTemplate;

    ExecutorService executor = Executors.newFixedThreadPool(5);

    public void storeCurrentFlightLocation(InAirFlightData inAirFlightData) {

        executor.submit(() -> {

            Query query = new Query(Criteria.where("aircraftId").is(inAirFlightData.getAircraftId()));
            Update update = new Update()
                    .set("location", new GeoJsonPoint(Double.parseDouble(inAirFlightData.getLongitude()), Double.parseDouble(inAirFlightData.getLatitude())));

            mongoTemplate.upsert(query,  update, LiveGeoData.class);
        });
    }


}

