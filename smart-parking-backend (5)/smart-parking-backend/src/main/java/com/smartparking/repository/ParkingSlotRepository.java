package com.smartparking.repository;

import com.smartparking.model.ParkingSlot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ParkingSlotRepository extends JpaRepository<ParkingSlot, Long> {
    List<ParkingSlot> findByStatus(ParkingSlot.SlotStatus status);
    List<ParkingSlot> findBySlotType(ParkingSlot.SlotType slotType);
    List<ParkingSlot> findByStatusAndSlotType(ParkingSlot.SlotStatus status, ParkingSlot.SlotType slotType);
    Optional<ParkingSlot> findBySlotNumber(String slotNumber);

    @Query("SELECT COUNT(p) FROM ParkingSlot p WHERE p.status = :status")
    long countByStatus(ParkingSlot.SlotStatus status);

    List<ParkingSlot> findByFloorAndZone(String floor, String zone);
}
