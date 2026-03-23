package com.smartparking.controller;

import com.smartparking.model.ParkingSlot;
import com.smartparking.repository.ParkingSlotRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/slots")
public class ParkingSlotController {

    @Autowired
    private ParkingSlotRepository slotRepository;

    @GetMapping
    public List<ParkingSlot> getAllSlots() {
        return slotRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ParkingSlot> getSlot(@PathVariable Long id) {
        return slotRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/available")
    public List<ParkingSlot> getAvailable() {
        return slotRepository.findByStatus(ParkingSlot.SlotStatus.AVAILABLE);
    }

    @GetMapping("/available/type/{type}")
    public List<ParkingSlot> getAvailableByType(@PathVariable ParkingSlot.SlotType type) {
        return slotRepository.findByStatusAndSlotType(ParkingSlot.SlotStatus.AVAILABLE, type);
    }

    @GetMapping("/stats")
    public ResponseEntity<Map<String, Long>> getStats() {
        return ResponseEntity.ok(Map.of(
                "total", slotRepository.count(),
                "available", slotRepository.countByStatus(ParkingSlot.SlotStatus.AVAILABLE),
                "occupied", slotRepository.countByStatus(ParkingSlot.SlotStatus.OCCUPIED),
                "reserved", slotRepository.countByStatus(ParkingSlot.SlotStatus.RESERVED),
                "maintenance", slotRepository.countByStatus(ParkingSlot.SlotStatus.MAINTENANCE)
        ));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ParkingSlot createSlot(@RequestBody ParkingSlot slot) {
        return slotRepository.save(slot);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ParkingSlot> updateSlot(@PathVariable Long id, @RequestBody ParkingSlot updated) {
        return slotRepository.findById(id).map(slot -> {
            slot.setSlotNumber(updated.getSlotNumber());
            slot.setSlotType(updated.getSlotType());
            slot.setStatus(updated.getStatus());
            slot.setFloor(updated.getFloor());
            slot.setZone(updated.getZone());
            slot.setPricePerHour(updated.getPricePerHour());
            return ResponseEntity.ok(slotRepository.save(slot));
        }).orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping("/{id}/status")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ParkingSlot> updateStatus(@PathVariable Long id,
                                                     @RequestBody Map<String, String> body) {
        return slotRepository.findById(id).map(slot -> {
            slot.setStatus(ParkingSlot.SlotStatus.valueOf(body.get("status")));
            return ResponseEntity.ok(slotRepository.save(slot));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> deleteSlot(@PathVariable Long id) {
        slotRepository.deleteById(id);
        return ResponseEntity.ok("Slot deleted");
    }
}
