package com.smartparking.controller;

import com.smartparking.model.User;
import com.smartparking.model.Vehicle;
import com.smartparking.repository.UserRepository;
import com.smartparking.repository.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

    @Autowired private VehicleRepository vehicleRepository;
    @Autowired private UserRepository userRepository;

    @GetMapping("/my")
    public List<Vehicle> myVehicles(Authentication auth) {
        User user = userRepository.findByUsername(auth.getName()).orElseThrow();
        return vehicleRepository.findByUserId(user.getId());
    }

    @PostMapping
    public ResponseEntity<?> addVehicle(@RequestBody Vehicle vehicle, Authentication auth) {
        if (vehicleRepository.existsByLicensePlate(vehicle.getLicensePlate()))
            return ResponseEntity.badRequest().body("License plate already registered");
        User user = userRepository.findByUsername(auth.getName()).orElseThrow();
        vehicle.setUser(user);
        return ResponseEntity.ok(vehicleRepository.save(vehicle));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteVehicle(@PathVariable Long id) {
        vehicleRepository.deleteById(id);
        return ResponseEntity.ok("Vehicle removed");
    }

    @GetMapping
    public List<Vehicle> all() {
        return vehicleRepository.findAll();
    }
}
