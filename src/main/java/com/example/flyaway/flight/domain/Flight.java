package com.example.flyaway.flight.domain;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Flight {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String airlineName;
    private String flightNumber;

    private LocalDateTime estDepartureTime;
    private LocalDateTime estArrivalTime;

    private int availableSeats;

    // Getters y setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getAirlineName() { return airlineName; }
    public void setAirlineName(String airlineName) { this.airlineName = airlineName; }

    public String getFlightNumber() { return flightNumber; }
    public void setFlightNumber(String flightNumber) { this.flightNumber = flightNumber; }

    public LocalDateTime getEstDepartureTime() { return estDepartureTime; }
    public void setEstDepartureTime(LocalDateTime estDepartureTime) { this.estDepartureTime = estDepartureTime; }

    public LocalDateTime getEstArrivalTime() { return estArrivalTime; }
    public void setEstArrivalTime(LocalDateTime estArrivalTime) { this.estArrivalTime = estArrivalTime; }

    public int getAvailableSeats() { return availableSeats; }
    public void setAvailableSeats(int availableSeats) { this.availableSeats = availableSeats; }
}
