package com.raw.ProjectA.repository;

import com.raw.ProjectA.model.LiveGeoData;
import org.springframework.data.geo.Distance;
import org.springframework.data.geo.Point;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LiveGeoDataReposiitory extends MongoRepository<LiveGeoData, String> {

    List<LiveGeoData> findLiveGeoDataNear(Point point, Distance maxDistance);
}
