package com.raw.ProjectA.repository;

import com.raw.ProjectA.model.FlyData;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface RecordFlyDataRepository extends MongoRepository<FlyData, Long> {
}

