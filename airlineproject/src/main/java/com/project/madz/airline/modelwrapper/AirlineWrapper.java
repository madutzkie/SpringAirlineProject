package com.project.madz.airline.modelwrapper;

import java.util.List;

import com.project.madz.airline.model.Airline;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class AirlineWrapper {
    
    private List<Airline> response;
}
