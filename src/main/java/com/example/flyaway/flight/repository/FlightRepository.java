package com.example.flyaway.flight.repository;

import com.example.flyaway.flight.domain.Flight;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FlightRepository extends JpaRepository<Flight, Long> {
    boolean existsByFlightNumber(String flightNumber);

    List<Flight> findByFlightNumberContainingIgnoreCase(String flightNumber);
    List<Flight> findByAirlineNameContainingIgnoreCase(String airlineName);
}
