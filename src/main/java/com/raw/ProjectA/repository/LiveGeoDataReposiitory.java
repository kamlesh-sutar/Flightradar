package com.raw.ProjectA.repository;

import com.raw.ProjectA.model.LiveGeoData;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface LiveGeoDataReposiitory extends MongoRepository<LiveGeoData, String> {
}
