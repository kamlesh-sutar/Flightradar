package com.raw.ProjectA.consumer;

import com.raw.ProjectA.service.FlightDataRecorder;
import com.raw.ProjectA.vo.FlyData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.EnableKafka;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@EnableKafka
public class FlightDataConsumer {

    @Autowired
    private FlightDataRecorder  flightDataRecorder;
    @KafkaListener(topics = "fly-data-topic", groupId = "flight-data-group")
    public void consume(FlyData flyData) {
        System.out.println("Consumed message: " + flyData.getAircraftId());
        flightDataRecorder.record(flyData);
    }
}
