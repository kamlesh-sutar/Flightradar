package com.raw.ProjectA.service;

import com.raw.ProjectA.repository.LiveGeoDataReposiitory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.geo.Distance;
import org.springframework.data.geo.Point;
import org.springframework.stereotype.Service;

@Service
public class LiveGeoDataService {

    @Autowired
    private LiveGeoDataReposiitory liveGeoDataReposiitory;

    public void getNearByAircraft(double latitude, double longitude, double maxDistance) {
        // Implementation to fetch nearby aircraft based on latitude and longitude

        Point location = new Point(longitude, latitude);
        Distance distance = new Distance(maxDistance);
        liveGeoDataReposiitory.find(location, distance);

    }
}
