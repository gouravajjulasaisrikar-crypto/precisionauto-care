package com.precisionauto.auth.config;

import com.precisionauto.auth.entity.Role;
import com.precisionauto.auth.entity.User;
import com.precisionauto.auth.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initUsers(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (userRepository.count() == 0) {
                // Seed Admin
                userRepository.save(new User(
                        "admin",
                        passwordEncoder.encode("admin123"),
                        "admin@precisionauto.com",
                        "System Administrator",
                        Role.ROLE_ADMIN
                ));

                // ==================== BAY 1 TECHNICIANS (5 Certified Techs) ====================
                userRepository.save(new User("alex", passwordEncoder.encode("tech123"), "alex@precisionauto.com", "Alex Mercer (Master Tech - Bay 1)", Role.ROLE_TECHNICIAN));
                userRepository.save(new User("technician", passwordEncoder.encode("tech123"), "technician@precisionauto.com", "Alex Mercer (Lead Tech - Bay 1)", Role.ROLE_TECHNICIAN));
                userRepository.save(new User("robert", passwordEncoder.encode("tech123"), "robert@precisionauto.com", "Robert Taylor (Hydraulics Specialist - Bay 1)", Role.ROLE_TECHNICIAN));
                userRepository.save(new User("ethan", passwordEncoder.encode("tech123"), "ethan@precisionauto.com", "Ethan Cole (Chassis & Suspension - Bay 1)", Role.ROLE_TECHNICIAN));
                userRepository.save(new User("liam", passwordEncoder.encode("tech123"), "liam@precisionauto.com", "Liam Bennett (Heavy Rigging Tech - Bay 1)", Role.ROLE_TECHNICIAN));
                userRepository.save(new User("brandon", passwordEncoder.encode("tech123"), "brandon@precisionauto.com", "Brandon Scott (Wheel Alignment - Bay 1)", Role.ROLE_TECHNICIAN));

                // ==================== BAY 2 TECHNICIANS (5 Certified Techs) ====================
                userRepository.save(new User("marcus", passwordEncoder.encode("tech123"), "marcus@precisionauto.com", "Marcus Vance (Sr. Tech - Bay 2)", Role.ROLE_TECHNICIAN));
                userRepository.save(new User("lucas", passwordEncoder.encode("tech123"), "lucas@precisionauto.com", "Lucas Miller (Engine Overhaul Tech - Bay 2)", Role.ROLE_TECHNICIAN));
                userRepository.save(new User("james", passwordEncoder.encode("tech123"), "james@precisionauto.com", "James Wilson (Transmission Specialist - Bay 2)", Role.ROLE_TECHNICIAN));
                userRepository.save(new User("ryan", passwordEncoder.encode("tech123"), "ryan@precisionauto.com", "Ryan Cooper (Brake & Rotor Specialist - Bay 2)", Role.ROLE_TECHNICIAN));
                userRepository.save(new User("tyler", passwordEncoder.encode("tech123"), "tyler@precisionauto.com", "Tyler Reed (Fuel & Exhaust Systems - Bay 2)", Role.ROLE_TECHNICIAN));

                // ==================== BAY 3 TECHNICIANS (5 Certified Techs) ====================
                userRepository.save(new User("david", passwordEncoder.encode("tech123"), "david@precisionauto.com", "David Chen (Diagnostics Specialist - Bay 3)", Role.ROLE_TECHNICIAN));
                userRepository.save(new User("kevin", passwordEncoder.encode("tech123"), "kevin@precisionauto.com", "Kevin Patel (ECU Firmware & Tuning - Bay 3)", Role.ROLE_TECHNICIAN));
                userRepository.save(new User("samuel", passwordEncoder.encode("tech123"), "samuel@precisionauto.com", "Samuel Green (Hybrid & EV Battery - Bay 3)", Role.ROLE_TECHNICIAN));
                userRepository.save(new User("nathan", passwordEncoder.encode("tech123"), "nathan@precisionauto.com", "Nathan White (Telematics & Sensors - Bay 3)", Role.ROLE_TECHNICIAN));
                userRepository.save(new User("daniel", passwordEncoder.encode("tech123"), "daniel@precisionauto.com", "Daniel Brooks (CAN-Bus & Wiring Tech - Bay 3)", Role.ROLE_TECHNICIAN));

                // Seed Customer
                userRepository.save(new User(
                        "customer",
                        passwordEncoder.encode("cust123"),
                        "customer@precisionauto.com",
                        "John Miller (Fleet Manager)",
                        Role.ROLE_CUSTOMER
                ));
            }
        };
    }
}
