package com.project.madz.airline.modelwrapper;

import java.util.List;

import com.project.madz.airline.model.Flight;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FlightWrapper {

    private List<Flight> response;
    
}
