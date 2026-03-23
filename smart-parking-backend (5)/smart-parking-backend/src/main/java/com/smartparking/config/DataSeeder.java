package com.smartparking.config;

import com.smartparking.model.ParkingSlot;
import com.smartparking.model.User;
import com.smartparking.repository.ParkingSlotRepository;
import com.smartparking.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.ArrayList;
import java.util.List;

@Configuration
public class DataSeeder {

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Bean
    public CommandLineRunner seedData(UserRepository userRepo, ParkingSlotRepository slotRepo) {
        return args -> {
            // Seed Admin
            if (!userRepo.existsByUsername("admin")) {
                userRepo.save(User.builder()
                        .username("admin")
                        .email("admin@smartparking.com")
                        .password(passwordEncoder.encode("admin123"))
                        .fullName("System Administrator")
                        .phone("9999999999")
                        .role(User.Role.ADMIN)
                        .build());
            }

            // Seed Demo User
            if (!userRepo.existsByUsername("user1")) {
                userRepo.save(User.builder()
                        .username("user1")
                        .email("user1@example.com")
                        .password(passwordEncoder.encode("user123"))
                        .fullName("Demo User")
                        .phone("8888888888")
                        .role(User.Role.USER)
                        .build());
            }

            // Seed Parking Slots
            if (slotRepo.count() == 0) {
                List<ParkingSlot> slots = new ArrayList<>();
                String[] floors = {"G", "1", "2"};
                String[] zones = {"A", "B", "C", "D"};
                ParkingSlot.SlotType[] types = {
                    ParkingSlot.SlotType.CAR, ParkingSlot.SlotType.BIKE,
                    ParkingSlot.SlotType.EV, ParkingSlot.SlotType.TRUCK
                };
                double[] prices = {50.0, 20.0, 60.0, 80.0};
                int counter = 1;

                for (String floor : floors) {
                    for (String zone : zones) {
                        for (int i = 1; i <= 5; i++) {
                            ParkingSlot.SlotType type = types[(counter - 1) % types.length];
                            double price = prices[(counter - 1) % prices.length];
                            ParkingSlot.SlotStatus status = (counter % 5 == 0)
                                    ? ParkingSlot.SlotStatus.OCCUPIED
                                    : ParkingSlot.SlotStatus.AVAILABLE;

                            slots.add(ParkingSlot.builder()
                                    .slotNumber(floor + "-" + zone + "-" + String.format("%02d", i))
                                    .slotType(type)
                                    .status(status)
                                    .floor(floor)
                                    .zone(zone)
                                    .pricePerHour(price)
                                    .build());
                            counter++;
                        }
                    }
                }
                slotRepo.saveAll(slots);
                System.out.println("✅ Seeded " + slots.size() + " parking slots.");
            }
        };
    }
}
