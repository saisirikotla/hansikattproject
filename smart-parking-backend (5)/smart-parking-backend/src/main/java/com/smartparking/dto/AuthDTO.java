package com.smartparking.dto;

import com.smartparking.model.ParkingSlot;
import com.smartparking.model.User;
import lombok.Data;
import jakarta.validation.constraints.*;

import java.time.LocalDateTime;

// ---- Auth DTOs ----
public class AuthDTO {

    @Data
    public static class LoginRequest {
        @NotBlank private String username;
        @NotBlank private String password;
    }

    @Data
    public static class RegisterRequest {
        @NotBlank private String username;
        @NotBlank @Email private String email;
        @NotBlank @Size(min = 6) private String password;
        private String fullName;
        private String phone;
    }

    @Data
    public static class AuthResponse {
        private String token;
        private String type = "Bearer";
        private Long id;
        private String username;
        private String email;
        private String fullName;
        private User.Role role;

        public AuthResponse(String token, Long id, String username, String email, String fullName, User.Role role) {
            this.token = token;
            this.id = id;
            this.username = username;
            this.email = email;
            this.fullName = fullName;
            this.role = role;
        }
    }
}
