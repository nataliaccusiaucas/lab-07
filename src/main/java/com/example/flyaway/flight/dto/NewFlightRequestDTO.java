package com.example.flyaway.flight.dto;

public class NewFlightRequestDTO {

    private String airlineName;
    private String flightNumber;
    private String estDepartureTime;
    private String estArrivalTime;  
    private int availableSeats;

    // Getters y Setters
    public String getAirlineName() {
        return airlineName;
    }
    public void setAirlineName(String airlineName) {
        this.airlineName = airlineName;
    }

    public String getFlightNumber() {
        return flightNumber;
    }
    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }

    public String getEstDepartureTime() {
        return estDepartureTime;
    }
    public void setEstDepartureTime(String estDepartureTime) {
        this.estDepartureTime = estDepartureTime;
    }

    public String getEstArrivalTime() {
        return estArrivalTime;
    }
    public void setEstArrivalTime(String estArrivalTime) {
        this.estArrivalTime = estArrivalTime;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }
    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }
}
