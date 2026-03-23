package com.smartparking.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "vehicles")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String licensePlate;

    private String brand;

    private String model;

    private String color;

    @Enumerated(EnumType.STRING)
    private ParkingSlot.SlotType vehicleType;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}
