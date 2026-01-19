package com.phegon.PhegonAirline.services;

import com.phegon.PhegonAirline.dtos.CreateFlightRequest;
import com.phegon.PhegonAirline.dtos.FlightDTO;
import com.phegon.PhegonAirline.dtos.Response;
import com.phegon.PhegonAirline.enums.City;
import com.phegon.PhegonAirline.enums.Country;
import com.phegon.PhegonAirline.enums.FlightStatus;

import java.time.LocalDate;
import java.util.List;

public interface FlightService {

    Response<?> createFlight(CreateFlightRequest createFlightRequest);
    Response<FlightDTO> getFlightById(Long id);
    Response<List<FlightDTO>> getAllFlights();
    Response<?> updateFlight(CreateFlightRequest createFlightRequest);
    Response<List<FlightDTO>> searchFlight(String departurePortIata, String arrivalPortIata, FlightStatus status, LocalDate departureDate);
    Response<List<City>> getAllCities();
    Response<List<Country>> getAllCountries();

}
