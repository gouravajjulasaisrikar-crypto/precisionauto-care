package com.precisionauto.booking.config;

import com.precisionauto.booking.entity.Booking;
import com.precisionauto.booking.repository.BookingRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initBookings(BookingRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                String today = LocalDate.now().toString();
                String tomorrow = LocalDate.now().plusDays(1).toString();

                Booking b1 = new Booking(
                        3L,
                        "FLT-101",
                        today + " 10:00",
                        "BAY-1",
                        "Fleet Preventive Inspection",
                        "Priority maintenance for delivery fleet"
                );
                b1.setStatus("IN_PROGRESS");
                b1.setTechnicianName("Alex Mercer (Master Tech)");
                repository.save(b1);

                Booking b2 = new Booking(
                        3L,
                        "FLT-202",
                        tomorrow + " 14:00",
                        "BAY-2",
                        "Brake Rotor Resurfacing",
                        "Driver reported high-speed pulsation"
                );
                b2.setStatus("CONFIRMED");
                b2.setTechnicianName("Marcus Vance (Sr. Tech)");
                repository.save(b2);

                Booking b3 = new Booking(
                        3L,
                        "FLT-303",
                        today + " 11:30",
                        "BAY-3",
                        "Multi-Point Electrical Diagnostics & ECU Tuning",
                        "Engine check light and sensor intermittent error"
                );
                b3.setStatus("IN_PROGRESS");
                b3.setTechnicianName("David Chen (Diagnostics Specialist)");
                repository.save(b3);

                Booking b4 = new Booking(
                        3L,
                        "FLT-404",
                        tomorrow + " 09:00",
                        "BAY-3",
                        "Hybrid Battery Health & Telematics Calibration",
                        "Scheduled diagnostic check for fleet hybrid battery"
                );
                b4.setStatus("CONFIRMED");
                b4.setTechnicianName("David Chen (Diagnostics Specialist)");
                repository.save(b4);
            }
        };
    }
}
