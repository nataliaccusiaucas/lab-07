package com.example.flyaway.booking.controller;

import com.example.flyaway.booking.domain.Booking;
import com.example.flyaway.booking.repository.BookingRepository;
import com.example.flyaway.flight.domain.Flight;
import com.example.flyaway.flight.repository.FlightRepository;
import com.example.flyaway.user.domain.User;
import com.example.flyaway.user.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

@RestController
@RequestMapping("/flights/book")
public class BookingController {

    private final BookingRepository bookingRepository;
    private final FlightRepository flightRepository;
    private final UserRepository userRepository;

    public BookingController(BookingRepository bookingRepository,
                             FlightRepository flightRepository,
                             UserRepository userRepository) {
        this.bookingRepository = bookingRepository;
        this.flightRepository = flightRepository;
        this.userRepository = userRepository;
    }

    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> createBooking(@RequestBody Booking booking) {
        User user = userRepository.findById(1L).orElse(null);
        if (user == null) return ResponseEntity.badRequest().body("User not found");

        Flight flight = flightRepository.findById(booking.getFlightId()).orElse(null);
        if (flight == null) return ResponseEntity.badRequest().body("Flight not found");

        if (flight.getAvailableSeats() <= 0) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("No seats available");
        }

        LocalDateTime now = LocalDateTime.now();
        LocalDateTime dep = parseTesterDate(flight.getEstDepartureTime());
        LocalDateTime arr = parseTesterDate(flight.getEstArrivalTime());
        if (dep != null && arr != null) {
            if (arr.isBefore(now)) return ResponseEntity.badRequest().body("Cannot book past flights");
            if (dep.isBefore(now) && arr.isAfter(now)) return ResponseEntity.badRequest().body("Flight is already in transit");
        }

        flight.setAvailableSeats(flight.getAvailableSeats() - 1);
        flightRepository.save(flight);

        booking.setCustomerId(user.getId());
        booking.setCustomerFirstName(user.getFirstName());
        booking.setCustomerLastName(user.getLastName());
        booking.setFlightNumber(flight.getFlightNumber());
        booking.setBookingDate(LocalDateTime.now());

        Booking saved = bookingRepository.save(booking);
        writeConfirmationEmail(saved, dep, arr);

        String json = toOrderedJson(saved);
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(json);
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getBooking(@PathVariable Long id) {
        return bookingRepository.findById(id)
                .map(b -> ResponseEntity.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .body(toOrderedJson(b)))
                .orElseGet(() -> ResponseEntity.badRequest().body("Booking not found"));
    }

    private String toOrderedJson(Booking b) {
        String bookingDate = (b.getBookingDate() != null) ? b.getBookingDate().toString() : null;
        StringBuilder sb = new StringBuilder();
        sb.append("{\n");
        sb.append("  \"id\": \"").append(b.getId()).append("\",\n");
        sb.append("  \"bookingDate\": \"").append(bookingDate).append("\",\n");
        sb.append("  \"flightId\": \"").append(b.getFlightId()).append("\",\n");
        sb.append("  \"flightNumber\": \"").append(escape(b.getFlightNumber())).append("\",\n");
        sb.append("  \"customerId\": \"").append(b.getCustomerId()).append("\",\n");
        sb.append("  \"customerFirstName\": \"").append(escape(b.getCustomerFirstName())).append("\",\n");
        sb.append("  \"customerLastName\": \"").append(escape(b.getCustomerLastName())).append("\"\n");
        sb.append("}");
        return sb.toString();
    }

    private String escape(String s) {
        return s == null ? "" : s.replace("\"", "\\\"");
    }

    private LocalDateTime parseTesterDate(String s) {
        if (s == null || s.isBlank()) return null;
        try {
            DateTimeFormatter f = DateTimeFormatter.ofPattern("EEE MMM dd HH:mm:ss z yyyy", Locale.ENGLISH);
            ZonedDateTime zdt = ZonedDateTime.parse(s, f);
            return zdt.withZoneSameInstant(ZoneId.systemDefault()).toLocalDateTime();
        } catch (Exception e) {
            return null;
        }
    }

    // Nice-to-have: “email” de confirmación
    private void writeConfirmationEmail(Booking b, LocalDateTime dep, LocalDateTime arr) {
        try {
            String fileName = "flight_booking_email_" + b.getId() + ".txt";
            Path out = Path.of("src", "main", "resources", fileName);
            String depIso = (dep != null) ? dep.toString() : "N/A";
            String arrIso = (arr != null) ? arr.toString() : "N/A";
            String body = """
                    Booking ID: %s
                    Customer: %s %s (id=%s)
                    Flight: %s (id=%s)
                    Departure: %s
                    Arrival: %s
                    BookingDate: %s
                    """.formatted(
                    b.getId(),
                    b.getCustomerFirstName(), b.getCustomerLastName(), b.getCustomerId(),
                    b.getFlightNumber(), b.getFlightId(),
                    depIso, arrIso,
                    b.getBookingDate() != null ? b.getBookingDate().toString() : "N/A"
            );
            Files.createDirectories(out.getParent());
            Files.writeString(out, body);
        } catch (IOException ignored) { }
    }
}
