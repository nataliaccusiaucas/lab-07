package com.example.flyaway.flight.controller;

import com.example.flyaway.flight.domain.Flight;
import com.example.flyaway.flight.dto.NewFlightRequestDTO;
import com.example.flyaway.flight.dto.FlightResponseDTO;
import com.example.flyaway.flight.service.FlightService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/flights")
public class FlightController {

    private final FlightService flightService;

    public FlightController(FlightService flightService) {
        this.flightService = flightService;
    }

    // Crear vuelo
    @PostMapping("/create")
    public ResponseEntity<FlightResponseDTO> createFlight(@Valid @RequestBody NewFlightRequestDTO dto) {
        Flight flight = flightService.createFlight(dto);

        FlightResponseDTO response = new FlightResponseDTO(
                flight.getId(),
                flight.getAirlineName(),
                flight.getFlightNumber(),
                flight.getEstDepartureTime(),
                flight.getEstArrivalTime(),
                flight.getAvailableSeats()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // Buscar vuelos
    @GetMapping("/search")
    public ResponseEntity<List<FlightResponseDTO>> searchFlights(
            @RequestParam(required = false) String flightNumber,
            @RequestParam(required = false) String airlineName) {

        List<Flight> flights = flightService.searchFlights(flightNumber, airlineName);

        List<FlightResponseDTO> responseList = flights.stream()
                .map(f -> new FlightResponseDTO(
                        f.getId(),
                        f.getAirlineName(),
                        f.getFlightNumber(),
                        f.getEstDepartureTime(),
                        f.getEstArrivalTime(),
                        f.getAvailableSeats()
                ))
                .collect(Collectors.toList());

        return ResponseEntity.ok(responseList);
    }
}
