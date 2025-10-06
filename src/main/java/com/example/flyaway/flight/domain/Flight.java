package com.example.flyaway.flight.domain;
import com.fasterxml.jackson.annotation.JsonProperty;


import jakarta.persistence.*;

@Entity
public class Flight {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String airlineName;
    private String flightNumber;
    private String estDepartureTime;
    private String estArrivalTime;
    private int availableSeats;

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

    
    @JsonProperty("id")
    public String getIdAsString() {
    return String.valueOf(id);       }

    }

 


