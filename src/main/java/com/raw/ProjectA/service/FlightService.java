package com.raw.ProjectA.service;

import com.raw.ProjectA.repository.FlightDataRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FlightService {

    @Autowired
    private FlightDataRepository flightDataRepository;

    public void createFlight(com.raw.ProjectA.model.Flight flight) {
        flightDataRepository.save(flight);
    }
}
