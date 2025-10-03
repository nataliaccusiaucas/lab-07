package com.example.flyaway.flight.dto;

import java.time.LocalDateTime;

public class FlightResponseDTO {
    private String id;
    private String airlineName;
    private String flightNumber;
    private LocalDateTime estDepartureTime;
    private LocalDateTime estArrivalTime;
    private int availableSeats;

    public FlightResponseDTO(Long id, String airlineName, String flightNumber,
                             LocalDateTime estDepartureTime, LocalDateTime estArrivalTime,
                             int availableSeats) {
        this.id = String.valueOf(id); 
        this.airlineName = airlineName;
        this.flightNumber = flightNumber;
        this.estDepartureTime = estDepartureTime;
        this.estArrivalTime = estArrivalTime;
        this.availableSeats = availableSeats;
    }

    // Getters
    public String getId() { return id; }
    public String getAirlineName() { return airlineName; }
    public String getFlightNumber() { return flightNumber; }
    public LocalDateTime getEstDepartureTime() { return estDepartureTime; }
    public LocalDateTime getEstArrivalTime() { return estArrivalTime; }
    public int getAvailableSeats() { return availableSeats; }
}
