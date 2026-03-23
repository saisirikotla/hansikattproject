package com.smartparking.controller;

import com.smartparking.dto.DashboardDTO;
import com.smartparking.model.Booking;
import com.smartparking.model.ParkingSlot;
import com.smartparking.repository.BookingRepository;
import com.smartparking.repository.ParkingSlotRepository;
import com.smartparking.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    @Autowired private ParkingSlotRepository slotRepository;
    @Autowired private BookingRepository bookingRepository;
    @Autowired private UserRepository userRepository;

    @GetMapping("/dashboard")
    public ResponseEntity<DashboardDTO> getDashboard() {
        long total = slotRepository.count();
        long available = slotRepository.countByStatus(ParkingSlot.SlotStatus.AVAILABLE);
        long occupied = slotRepository.countByStatus(ParkingSlot.SlotStatus.OCCUPIED);
        long reserved = slotRepository.countByStatus(ParkingSlot.SlotStatus.RESERVED);
        long maintenance = slotRepository.countByStatus(ParkingSlot.SlotStatus.MAINTENANCE);
        long totalBookings = bookingRepository.count();
        long activeBookings = bookingRepository.countByStatus(Booking.BookingStatus.CHECKED_IN)
                           + bookingRepository.countByStatus(Booking.BookingStatus.CONFIRMED);
        long completedBookings = bookingRepository.countByStatus(Booking.BookingStatus.COMPLETED);
        long totalUsers = userRepository.count();
        Double revenue = bookingRepository.getTotalRevenue();
        double occupancyRate = total > 0 ? ((double)(occupied + reserved) / total) * 100 : 0;

        return ResponseEntity.ok(new DashboardDTO(
                total, available, occupied, reserved, maintenance,
                totalBookings, activeBookings, completedBookings,
                totalUsers, revenue != null ? revenue : 0.0, occupancyRate));
    }
}
