package com.raw.ProjectA.consumer;

import com.raw.ProjectA.service.AircraftDataService;
import com.raw.ProjectA.service.FlightDataRecorder;
import com.raw.ProjectA.vo.InAirFlightData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.EnableKafka;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@EnableKafka
public class FlightDataConsumer {

    @Autowired
    private FlightDataRecorder  flightDataRecorder;
    @Autowired
    private AircraftDataService aircraftDataService;
    @KafkaListener(topics = "fly-data-topic", groupId = "flight-data-group")
    public void consume(InAirFlightData inAirFlightData) {
        //System.out.println("Consumed message: " + inAirFlightData.getAircraftId());
        aircraftDataService.storeCurrentFlightLocation(inAirFlightData);
        flightDataRecorder.record(inAirFlightData);
    }
}
