package com.raw.ProjectA.controller;

import com.raw.ProjectA.vo.FlightVo;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/flight")
public class FlightController {



    @PostMapping
    public void createFlight(@Valid @RequestBody FlightVo flightVo) {


    }
}
