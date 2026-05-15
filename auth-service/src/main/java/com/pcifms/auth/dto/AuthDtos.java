package com.pcifms.auth.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

public class AuthDtos {

    @Data
    public static class LoginRequest {
        @NotBlank private String username;
        @NotBlank private String password;
    }

    @Data
    public static class RegisterRequest {
        @NotBlank @Size(min=3, max=50) private String username;
        @NotBlank @Email private String email;
        @NotBlank @Size(min=8) private String password;
        @NotBlank private String fullName;
        @NotBlank private String phone;
        private String role = "CITIZEN";
        private String badgeNumber;
        private String stationId;
        private String districtId;
    }

    @Data
    public static class AuthResponse {
        private String token;
        private String username;
        private String role;
        private String userId;
        private String fullName;
        private String message;

        public AuthResponse(String token, String username, String role, String userId, String fullName) {
            this.token = token;
            this.username = username;
            this.role = role;
            this.userId = userId;
            this.fullName = fullName;
            this.message = "Login successful";
        }
    }

    @Data
    public static class ChangePasswordRequest {
        @NotBlank private String oldPassword;
        @NotBlank @Size(min=8) private String newPassword;
    }
}
