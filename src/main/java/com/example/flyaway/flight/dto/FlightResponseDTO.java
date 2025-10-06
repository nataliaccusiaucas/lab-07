package com.example.flyaway.flight.dto;

public class FlightResponseDTO {
    private Long id;
    private String airlineName;
    private String flightNumber;
    private String estDepartureTime;
    private String estArrivalTime;
    private int availableSeats;

    public FlightResponseDTO() {}

    public FlightResponseDTO(Long id, String airlineName, String flightNumber,
                             String estDepartureTime, String estArrivalTime, int availableSeats) {
        this.id = id;
        this.airlineName = airlineName;
        this.flightNumber = flightNumber;
        this.estDepartureTime = estDepartureTime;
        this.estArrivalTime = estArrivalTime;
        this.availableSeats = availableSeats;
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getAirlineName() { return airlineName; }
    public void setAirlineName(String airlineName) { this.airlineName = airlineName; }

    public String getFlightNumber() { return flightNumber; }
    public void setFlightNumber(String flightNumber) { this.flightNumber = flightNumber; }

    public String getEstDepartureTime() { return estDepartureTime; }
    public void setEstDepartureTime(String estDepartureTime) { this.estDepartureTime = estDepartureTime; }

    public String getEstArrivalTime() { return estArrivalTime; }
    public void setEstArrivalTime(String estArrivalTime) { this.estArrivalTime = estArrivalTime; }

    public int getAvailableSeats() { return availableSeats; }
    public void setAvailableSeats(int availableSeats) { this.availableSeats = availableSeats; }
}
