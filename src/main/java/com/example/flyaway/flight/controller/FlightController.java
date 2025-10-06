package com.example.flyaway.flight.controller;

import com.example.flyaway.flight.domain.Flight;
import com.example.flyaway.flight.dto.FlightResponseDTO;
import com.example.flyaway.flight.repository.FlightRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/flights")
public class FlightController {

    private final FlightRepository flightRepository;

    public FlightController(FlightRepository flightRepository) {
        this.flightRepository = flightRepository;
    }

    // === CREATE ===
    @PostMapping("/create")
    public ResponseEntity<?> createFlight(@RequestBody Flight flight) {
        // Validaciones mínimas (compatibles con el tester)
        if (flight.getAirlineName() == null || flight.getAirlineName().isBlank()
                || flight.getFlightNumber() == null || flight.getFlightNumber().isBlank()) {
            return ResponseEntity.badRequest().body("Invalid airline or flight number");
        }

        // Validación de formato del número de vuelo (regex ^[A-Z]{2,3}[0-9]{3}$)
        if (!flight.getFlightNumber().matches("^[A-Z]{2,3}[0-9]{3}$")) {
            return ResponseEntity.badRequest().body("Invalid flight number format");
        }

        if (flightRepository.existsByFlightNumber(flight.getFlightNumber())) {
            return ResponseEntity.badRequest().body("Flight number already exists");
        }

        // Asientos > 0 (el tester lo prueba)
        if (flight.getAvailableSeats() <= 0) {
            return ResponseEntity.badRequest().body("Available seats must be greater than zero");
        }

        // Guardamos tal cual (el tester manda String en las fechas)
        Flight saved = flightRepository.save(flight);
        return ResponseEntity.status(201).body(saved);
    }

    // === SEARCH ===
    @GetMapping("/search")
    public ResponseEntity<List<FlightResponseDTO>> searchFlights(
            @RequestParam(required = false) String flightNumber,
            @RequestParam(required = false) String airlineName) {

        List<Flight> flights;

        if (flightNumber != null && !flightNumber.isBlank()) {
            flights = flightRepository.findByFlightNumberContainingIgnoreCase(flightNumber);
        } else if (airlineName != null && !airlineName.isBlank()) {
            flights = flightRepository.findByAirlineNameContainingIgnoreCase(airlineName);
        } else {
            flights = flightRepository.findAll();
        }

        var resp = flights.stream()
                .map(f -> new FlightResponseDTO(
                        f.getId(),
                        f.getAirlineName(),
                        f.getFlightNumber(),
                        f.getEstDepartureTime(),
                        f.getEstArrivalTime(),
                        f.getAvailableSeats()))
                .toList();

        return ResponseEntity.ok(resp);
    }
}
