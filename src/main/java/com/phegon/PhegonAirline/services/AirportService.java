package com.phegon.PhegonAirline.services;

import com.phegon.PhegonAirline.dtos.AirportDTO;
import com.phegon.PhegonAirline.dtos.Response;

import java.util.List;

public interface AirportService {

    Response<?> createAirport(AirportDTO airportDTO);

    Response<?> updateAirport(AirportDTO airportDTO);

    Response<List<AirportDTO>> getAllAirports();

    Response<AirportDTO> getAirportById(Long id);

}
