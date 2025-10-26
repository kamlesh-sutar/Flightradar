package com.raw.ProjectA.repository;

import com.raw.ProjectA.model.Flight;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FlightDataRepository extends MongoRepository<Flight, String> {
}
