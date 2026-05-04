package com.project.madz.airline.services;

import java.util.List;

import com.project.madz.airline.model.Airline;
import com.project.madz.airline.model.Airport;
import com.project.madz.airline.model.Flight;

public interface AirlabsService {
    
    public List<Airline> viewAirlines();
    public List<Airport> viewAirports();
    public List<Flight> searchFlight(String dep_iata);


}
