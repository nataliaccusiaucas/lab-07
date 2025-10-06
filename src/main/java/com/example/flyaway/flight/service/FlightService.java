package com.example.flyaway.flight.service;

import com.example.flyaway.flight.domain.Flight;
import com.example.flyaway.flight.dto.NewFlightRequestDTO;
import com.example.flyaway.flight.repository.FlightRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FlightService {

    private final FlightRepository flightRepository;

    public FlightService(FlightRepository flightRepository) {
        this.flightRepository = flightRepository;
    }

    // Crear vuelo
    public Flight createFlight(NewFlightRequestDTO dto) {
        if (flightRepository.existsByFlightNumber(dto.getFlightNumber())) {
            throw new IllegalArgumentException("Flight number already exists");
        }

        Flight flight = new Flight();
        flight.setAirlineName(dto.getAirlineName());
        flight.setFlightNumber(dto.getFlightNumber());
        // Guardamos las fechas como String para que coincidan con el formato del tester
        flight.setEstDepartureTime(dto.getEstDepartureTime());
        flight.setEstArrivalTime(dto.getEstArrivalTime());
        flight.setAvailableSeats(dto.getAvailableSeats());

        return flightRepository.save(flight);
    }

    // Buscar vuelos
    public List<Flight> searchFlights(String flightNumber, String airlineName) {
        if (flightNumber != null && !flightNumber.isBlank()) {
            return flightRepository.findByFlightNumberContainingIgnoreCase(flightNumber);
        }
        if (airlineName != null && !airlineName.isBlank()) {
            return flightRepository.findByAirlineNameContainingIgnoreCase(airlineName);
        }
        return flightRepository.findAll();
    }
}
