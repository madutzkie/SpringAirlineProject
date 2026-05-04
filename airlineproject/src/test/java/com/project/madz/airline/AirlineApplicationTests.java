package com.project.madz.airline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import com.project.madz.airline.model.Flight;
import com.project.madz.airline.modelwrapper.FlightWrapper;
import com.project.madz.airline.services.AirlabsServiceImpl;

@ExtendWith(MockitoExtension.class)
@SpringBootTest
class AirlineApplicationTests {

	@Mock
	RestTemplate restTemplate;

	@InjectMocks
	AirlabsServiceImpl airlabsService;

	@Test
	void testFlightIsReturnedTotheList(){
		// Sample Flight
		Flight flight = new Flight("232", "NRT", "NH", "BRU","", "", "null", "null");
		
		//wrapper that contains the list of flights
		FlightWrapper wrapper = new FlightWrapper();
		List<Flight> list = List.of(flight);
		wrapper.setResponse(list);

		// ResposneEntity that returns the wrapper
		ResponseEntity<FlightWrapper> response = new ResponseEntity<>(wrapper, HttpStatus.OK);

		//Mock method
		when(restTemplate.getForEntity(anyString(), eq(FlightWrapper.class))).thenReturn(response);

		List<Flight> result = airlabsService.searchFlight("NRT");
		assertEquals(1, result.size());
	}

}
