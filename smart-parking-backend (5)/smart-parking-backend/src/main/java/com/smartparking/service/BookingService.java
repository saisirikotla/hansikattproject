package com.smartparking.service;

import com.smartparking.dto.BookingDTO;
import com.smartparking.model.Booking;
import com.smartparking.model.ParkingSlot;
import com.smartparking.model.User;
import com.smartparking.model.Vehicle;
import com.smartparking.repository.BookingRepository;
import com.smartparking.repository.ParkingSlotRepository;
import com.smartparking.repository.UserRepository;
import com.smartparking.repository.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookingService {

    @Autowired private BookingRepository bookingRepository;
    @Autowired private ParkingSlotRepository slotRepository;
    @Autowired private UserRepository userRepository;
    @Autowired private VehicleRepository vehicleRepository;

    @Transactional
    public BookingDTO.BookingResponse createBooking(BookingDTO.CreateRequest req, String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        ParkingSlot slot = slotRepository.findById(req.getParkingSlotId())
                .orElseThrow(() -> new RuntimeException("Slot not found"));
        Vehicle vehicle = vehicleRepository.findById(req.getVehicleId())
                .orElseThrow(() -> new RuntimeException("Vehicle not found"));

        if (slot.getStatus() != ParkingSlot.SlotStatus.AVAILABLE)
            throw new RuntimeException("Slot is not available");

        long hours = Duration.between(req.getStartTime(), req.getEndTime()).toHours();
        if (hours <= 0) throw new RuntimeException("Invalid booking duration");

        double amount = hours * slot.getPricePerHour();

        Booking booking = Booking.builder()
                .user(user)
                .parkingSlot(slot)
                .vehicle(vehicle)
                .startTime(req.getStartTime())
                .endTime(req.getEndTime())
                .totalAmount(amount)
                .status(Booking.BookingStatus.CONFIRMED)
                .build();

        slot.setStatus(ParkingSlot.SlotStatus.RESERVED);
        slotRepository.save(slot);

        return toResponse(bookingRepository.save(booking));
    }

    @Transactional
    public BookingDTO.BookingResponse checkIn(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
        booking.setCheckInTime(LocalDateTime.now());
        booking.setStatus(Booking.BookingStatus.CHECKED_IN);
        booking.getParkingSlot().setStatus(ParkingSlot.SlotStatus.OCCUPIED);
        slotRepository.save(booking.getParkingSlot());
        return toResponse(bookingRepository.save(booking));
    }

    @Transactional
    public BookingDTO.BookingResponse checkOut(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
        booking.setCheckOutTime(LocalDateTime.now());
        booking.setStatus(Booking.BookingStatus.COMPLETED);
        booking.getParkingSlot().setStatus(ParkingSlot.SlotStatus.AVAILABLE);
        slotRepository.save(booking.getParkingSlot());
        return toResponse(bookingRepository.save(booking));
    }

    @Transactional
    public BookingDTO.BookingResponse cancelBooking(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
        if (booking.getStatus() == Booking.BookingStatus.COMPLETED)
            throw new RuntimeException("Cannot cancel a completed booking");
        booking.setStatus(Booking.BookingStatus.CANCELLED);
        booking.getParkingSlot().setStatus(ParkingSlot.SlotStatus.AVAILABLE);
        slotRepository.save(booking.getParkingSlot());
        return toResponse(bookingRepository.save(booking));
    }

    public List<BookingDTO.BookingResponse> getUserBookings(String username) {
        User user = userRepository.findByUsername(username).orElseThrow();
        return bookingRepository.findByUserIdOrderByCreatedAtDesc(user.getId())
                .stream().map(this::toResponse).collect(Collectors.toList());
    }

    public List<BookingDTO.BookingResponse> getAllBookings() {
        return bookingRepository.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    private BookingDTO.BookingResponse toResponse(Booking b) {
        BookingDTO.BookingResponse r = new BookingDTO.BookingResponse();
        r.setId(b.getId());
        r.setUserId(b.getUser().getId());
        r.setUsername(b.getUser().getUsername());
        r.setParkingSlotId(b.getParkingSlot().getId());
        r.setSlotNumber(b.getParkingSlot().getSlotNumber());
        r.setFloor(b.getParkingSlot().getFloor());
        r.setZone(b.getParkingSlot().getZone());
        if (b.getVehicle() != null) {
            r.setVehicleId(b.getVehicle().getId());
            r.setLicensePlate(b.getVehicle().getLicensePlate());
        }
        r.setStartTime(b.getStartTime());
        r.setEndTime(b.getEndTime());
        r.setCheckInTime(b.getCheckInTime());
        r.setCheckOutTime(b.getCheckOutTime());
        r.setTotalAmount(b.getTotalAmount());
        r.setStatus(b.getStatus());
        r.setCreatedAt(b.getCreatedAt());
        return r;
    }
}
