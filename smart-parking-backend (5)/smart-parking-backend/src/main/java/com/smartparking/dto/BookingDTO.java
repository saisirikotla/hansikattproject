package com.smartparking.dto;

import com.smartparking.model.Booking;
import lombok.Data;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

public class BookingDTO {

    @Data
    public static class CreateRequest {
        @NotNull private Long parkingSlotId;
        @NotNull private Long vehicleId;
        @NotNull private LocalDateTime startTime;
        @NotNull private LocalDateTime endTime;
    }

    @Data
    public static class BookingResponse {
        private Long id;
        private Long userId;
        private String username;
        private Long parkingSlotId;
        private String slotNumber;
        private String floor;
        private String zone;
        private Long vehicleId;
        private String licensePlate;
        private LocalDateTime startTime;
        private LocalDateTime endTime;
        private LocalDateTime checkInTime;
        private LocalDateTime checkOutTime;
        private Double totalAmount;
        private Booking.BookingStatus status;
        private LocalDateTime createdAt;
    }
}
