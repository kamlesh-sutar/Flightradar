package com.raw.ProjectA.service;

import com.raw.ProjectA.model.LiveGeoData;
import com.raw.ProjectA.repository.LiveGeoDataReposiitory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.geo.Distance;
import org.springframework.data.geo.Metrics;
import org.springframework.data.geo.Point;
import org.springframework.data.mongodb.core.geo.GeoJsonPoint;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LiveGeoDataService {

    @Autowired
    private LiveGeoDataReposiitory liveGeoDataReposiitory;

    public List<LiveGeoData> getNearByAircraft(double latitude, double longitude, double maxDistance) {

        // Implementation to fetch nearby aircraft based on latitude and longitude
        GeoJsonPoint location = new GeoJsonPoint(longitude, latitude);
        Distance distance = new Distance(maxDistance, Metrics.KILOMETERS);
        return liveGeoDataReposiitory.findByLocationNear(location, distance);

    }
}
