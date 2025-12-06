package com.raw.ProjectA.service;

import com.raw.ProjectA.model.Flight;
import com.raw.ProjectA.repository.FlightDataRepository;
import com.raw.ProjectA.transformer.FlightDataMapper;
import com.raw.ProjectA.vo.FlightVo;
import org.mapstruct.factory.Mappers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Service class for managing flight data
 */

@Service
public class FlightService {

    /**
     * Create flight which is going to take off from airport in future
     */
    @Autowired
    private FlightDataRepository flightDataRepository;

    private FlightDataMapper flightDataMapper = Mappers.getMapper(FlightDataMapper.class);

    public void createFlight(FlightVo flightVo) {

            Flight flight = flightDataMapper.mapFlightVOtoFlight(flightVo);
            flightDataRepository.save(flight);

    }
}
