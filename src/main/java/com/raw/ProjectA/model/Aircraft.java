package com.raw.ProjectA.model;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class Aircraft {

    private String id;
    @NotBlank(message = "Aircraft name is mandatory")
    private String name;
    @NotBlank(message = "Aircraft owner is mandatory")
    private String owner;
    @NotNull(message = "Aircraft type is mandatory")
    private String type;
    @NotNull(message = "Aircraft registration is mandatory")
    private String registration;
    @NotNull(message = "Aircraft country of registration is mandatory")
    private String countryOfReg;

    @Size(min = 8, message = "Password must be at least 8 characters long.")
    private String serialNo;

    private Boolean isFlying = false;
    private Flight currentFlight;
}
