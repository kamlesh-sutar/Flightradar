package com.raw.ProjectA.controller;

import com.raw.ProjectA.service.FlightService;
import com.raw.ProjectA.vo.FlightVo;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/flight")
public class FlightController {

    @Autowired
    private FlightService flightService;

    @PostMapping
    public ResponseEntity createFlight(@Valid @RequestBody FlightVo flightVo) {

        flightService.createFlight(flightVo);
        ResponseEntity responseEntity = ResponseEntity.accepted().build();
        return responseEntity;
    }
}
