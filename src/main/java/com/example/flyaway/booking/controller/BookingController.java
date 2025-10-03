package com.example.flyaway.booking.controller;

import com.example.flyaway.booking.dto.BookingResponseDTO;
import com.example.flyaway.booking.dto.FlightBookRequestDTO;
import com.example.flyaway.booking.service.BookingService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/flights")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    // Crear una reserva usando el userId que ya viene del filtro JWT
    @PostMapping("/book")
    public ResponseEntity<BookingResponseDTO> book(@RequestBody FlightBookRequestDTO dto) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Long userId = (Long) auth.getPrincipal(); // el JwtAuthenticationFilter mete el userId aquí

        return ResponseEntity.ok(bookingService.book(dto.getFlightId(), userId));
    }

    // Obtener una reserva existente por su id
    @GetMapping("/book/{id}")
    public ResponseEntity<BookingResponseDTO> getBooking(@PathVariable Long id) {
        return ResponseEntity.ok(bookingService.getBooking(id));
    }
}
