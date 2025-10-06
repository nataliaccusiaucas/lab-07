package com.example.flyaway.booking.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.time.LocalDateTime;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
        "id",
        "bookingDate",
        "flightId",
        "flightNumber",
        "customerId",
        "customerFirstName",
        "customerLastName"
})
public class BookingResponseDTO {

    private String id;
    private LocalDateTime bookingDate;
    private String flightId;
    private String flightNumber;
    private String customerId;
    private String customerFirstName;
    private String customerLastName;

    // ====== GETTERS & SETTERS ======

    public String getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = (id != null) ? id.toString() : null;
    }

    public LocalDateTime getBookingDate() {
        return bookingDate;
    }
    public void setBookingDate(LocalDateTime bookingDate) {
        this.bookingDate = bookingDate;
    }

    public String getFlightId() {
        return flightId;
    }
    public void setFlightId(Long flightId) {
        this.flightId = (flightId != null) ? flightId.toString() : null;
    }

    public String getFlightNumber() {
        return flightNumber;
    }
    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }

    public String getCustomerId() {
        return customerId;
    }
    public void setCustomerId(Long customerId) {
        this.customerId = (customerId != null) ? customerId.toString() : null;
    }

    public String getCustomerFirstName() {
        return customerFirstName;
    }
    public void setCustomerFirstName(String customerFirstName) {
        this.customerFirstName = customerFirstName;
    }

    public String getCustomerLastName() {
        return customerLastName;
    }
    public void setCustomerLastName(String customerLastName) {
        this.customerLastName = customerLastName;
    }
}
