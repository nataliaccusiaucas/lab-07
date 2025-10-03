package com.example.flyaway.flight.dto;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import java.time.LocalDateTime;
import com.fasterxml.jackson.annotation.JsonFormat;

public class NewFlightRequestDTO {
    @NotBlank
    private String airlineName;

    @NotBlank
    @Pattern(regexp = "^[A-Z]{2,3}[0-9]{3}$", message = "Invalid flight number format")
    private String flightNumber;

    @JsonFormat(pattern = "EEE MMM dd HH:mm:ss z yyyy", locale = "en")
    private LocalDateTime estDepartureTime;

    @JsonFormat(pattern = "EEE MMM dd HH:mm:ss z yyyy", locale = "en")
    private LocalDateTime estArrivalTime;

    @Min(1)
    private int availableSeats;

    // Getters & Setters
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

    public LocalDateTime getEstDepartureTime() {
        return estDepartureTime;
    }

    public void setEstDepartureTime(LocalDateTime estDepartureTime) {
        this.estDepartureTime = estDepartureTime;
    }

    public LocalDateTime getEstArrivalTime() {
        return estArrivalTime;
    }

    public void setEstArrivalTime(LocalDateTime estArrivalTime) {
        this.estArrivalTime = estArrivalTime;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }
}

