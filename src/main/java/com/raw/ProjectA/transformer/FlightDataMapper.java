package com.raw.ProjectA.transformer;

import com.raw.ProjectA.model.Flight;
import com.raw.ProjectA.vo.FlightVo;
import org.mapstruct.Mapper;

@Mapper
public interface FlightDataMapper {

    Flight mapFlightVOtoFlight(FlightVo flightVo);
}
