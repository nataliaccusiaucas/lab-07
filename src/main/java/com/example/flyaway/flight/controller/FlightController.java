package com.example.flyaway.flight.controller;

import com.example.flyaway.flight.domain.Flight;
import com.example.flyaway.flight.dto.NewFlightRequestDTO;
import com.example.flyaway.flight.service.FlightService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/flights")
public class FlightController {

    private final FlightService flightService;

    public FlightController(FlightService flightService) {
        this.flightService = flightService;
    }

    @PostMapping("/create")
    public ResponseEntity<Flight> createFlight(@Valid @RequestBody NewFlightRequestDTO dto) {
        Flight flight = flightService.createFlight(dto);
        return ResponseEntity.status(201).body(flight);
    }

    @GetMapping("/search")
    public ResponseEntity<List<Flight>> searchFlights(
            @RequestParam(required = false) String flightNumber,
            @RequestParam(required = false) String airlineName) {
        return ResponseEntity.ok(flightService.searchFlights(flightNumber, airlineName));
    }
}
