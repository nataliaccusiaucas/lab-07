package com.example.flyaway.booking.repository;
import com.example.flyaway.booking.domain.Booking;

import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking, Long> {
}
