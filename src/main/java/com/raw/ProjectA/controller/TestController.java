package com.raw.ProjectA.controller;

import com.raw.ProjectA.model.Aircraft;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.raw.ProjectA.service.TestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@RestController
@RequestMapping(value = "/test")
public class TestController {

    @Autowired
    private TestService testService;

    private static final Logger logger = LoggerFactory.getLogger(TestController.class);

    @GetMapping(value = "/get/{id}",
            produces = {"application/json"}//,
            //consumes = {"application/json"}//,
            //params = {"type=test"}, // Restricts function to specific param.
            //headers= {"API-key=322131"}
            )
    public ResponseEntity<String> testGet(
            @PathVariable("id") Long userId,
            @RequestParam(value = "includeDetails", defaultValue = "false",  required = false) boolean includeDetails,
            @RequestHeader(value = "API-key", required = false) String apiKey
            //@RequestBody (required = false) String body,
            //@CookieValue("sessionId") String sessionId
            //@MatrixVariable(pathVar = "id", name = "color", required = false) String color, // GET /products/electronics;color=black;brand=sony
            //@MatrixVariable(pathVar = "id", name = "brand", required = false) String brand // Not enabled by default, need to enable from WebMvcConfigurer
          //  @ModelAttribute String model  // Maps pathParam to object
    ) {

        logger.info("Entry ");

//        throw new CustomProjectException("SOS from developer", 1001);
        String test = testService.getRandomString();
//        return test;
        return ResponseEntity.status(HttpStatus.OK).body(test);
    }

    @PostMapping
    public void createAircraft(@Valid @RequestBody Aircraft aircraft) {
        logger.info("Entry ");
    }
}
