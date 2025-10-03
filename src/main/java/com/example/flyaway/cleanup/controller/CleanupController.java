package com.example.flyaway.cleanup.controller;

import com.example.flyaway.user.repository.UserRepository;
import com.example.flyaway.flight.repository.FlightRepository;
import com.example.flyaway.booking.repository.BookingRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cleanup")
public class CleanupController {

    private final UserRepository userRepository;
    private final FlightRepository flightRepository;
    private final BookingRepository bookingRepository;

    public CleanupController(UserRepository userRepository,
                             FlightRepository flightRepository,
                             BookingRepository bookingRepository) {
        this.userRepository = userRepository;
        this.flightRepository = flightRepository;
        this.bookingRepository = bookingRepository;
    }

    @DeleteMapping("/all")
    public ResponseEntity<Void> cleanup() {
        bookingRepository.deleteAll();
        flightRepository.deleteAll();
        userRepository.deleteAll();
        return ResponseEntity.noContent().build();
    }
}
