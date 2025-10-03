package com.example.flyaway.booking.service;
import com.example.flyaway.booking.domain.Booking;
import com.example.flyaway.booking.dto.BookingResponseDTO;
import com.example.flyaway.booking.exception.BookingException;
import com.example.flyaway.booking.repository.BookingRepository;
import com.example.flyaway.flight.domain.Flight;
import com.example.flyaway.flight.repository.FlightRepository;
import com.example.flyaway.user.domain.User;
import com.example.flyaway.user.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final FlightRepository flightRepository;
    private final UserRepository userRepository;

    public BookingService(BookingRepository bookingRepository, 
                          FlightRepository flightRepository, 
                          UserRepository userRepository) {
        this.bookingRepository = bookingRepository;
        this.flightRepository = flightRepository;
        this.userRepository = userRepository;
    }

    public BookingResponseDTO book(Long flightId, Long userId) {
        Flight flight = flightRepository.findById(flightId)
                .orElseThrow(() -> new BookingException("Flight not found"));

        if (flight.getAvailableSeats() <= 0) {
            throw new BookingException("No seats available");
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new BookingException("User not found"));

        // reservar
        flight.setAvailableSeats(flight.getAvailableSeats() - 1);
        flightRepository.save(flight);

        Booking booking = new Booking();
        booking.setBookingDate(LocalDateTime.now());
        booking.setFlightId(flight.getId());
        booking.setFlightNumber(flight.getFlightNumber());
        booking.setCustomerId(user.getId());
        booking.setCustomerFirstName(user.getFirstName());
        booking.setCustomerLastName(user.getLastName());

        Booking saved = bookingRepository.save(booking);

        BookingResponseDTO response = new BookingResponseDTO();
        response.setId(saved.getId());
        response.setBookingDate(saved.getBookingDate());
        response.setFlightId(saved.getFlightId());
        response.setFlightNumber(saved.getFlightNumber());
        response.setCustomerId(saved.getCustomerId());
        response.setCustomerFirstName(saved.getCustomerFirstName());
        response.setCustomerLastName(saved.getCustomerLastName());

        return response;
    }

    public BookingResponseDTO getBooking(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new BookingException("Booking not found"));

        BookingResponseDTO response = new BookingResponseDTO();
        response.setId(booking.getId());
        response.setBookingDate(booking.getBookingDate());
        response.setFlightId(booking.getFlightId());
        response.setFlightNumber(booking.getFlightNumber());
        response.setCustomerId(booking.getCustomerId());
        response.setCustomerFirstName(booking.getCustomerFirstName());
        response.setCustomerLastName(booking.getCustomerLastName());

        return response;
    }
}
