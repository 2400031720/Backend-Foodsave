package com.foodsave.backend.dto.response;

import com.foodsave.backend.enums.Role;

public class AuthResponse {

    private String accessToken;
    private String refreshToken;
    private String tokenType = "Bearer";
    private Long userId;
    private String fullName;
    private String email;
    private Role role;
    private boolean isVerified;
    private String message;

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private String accessToken;
        private String refreshToken;
        private String tokenType = "Bearer";
        private Long userId;
        private String fullName;
        private String email;
        private Role role;
        private boolean isVerified;
        private String message;

        public Builder accessToken(String v) { this.accessToken = v; return this; }
        public Builder refreshToken(String v) { this.refreshToken = v; return this; }
        public Builder tokenType(String v) { this.tokenType = v; return this; }
        public Builder userId(Long v) { this.userId = v; return this; }
        public Builder fullName(String v) { this.fullName = v; return this; }
        public Builder email(String v) { this.email = v; return this; }
        public Builder role(Role v) { this.role = v; return this; }
        public Builder isVerified(boolean v) { this.isVerified = v; return this; }
        public Builder message(String v) { this.message = v; return this; }

        public AuthResponse build() {
            AuthResponse r = new AuthResponse();
            r.accessToken = this.accessToken;
            r.refreshToken = this.refreshToken;
            r.tokenType = this.tokenType;
            r.userId = this.userId;
            r.fullName = this.fullName;
            r.email = this.email;
            r.role = this.role;
            r.isVerified = this.isVerified;
            r.message = this.message;
            return r;
        }
    }

    public String getAccessToken() { return accessToken; }
    public String getRefreshToken() { return refreshToken; }
    public String getTokenType() { return tokenType; }
    public Long getUserId() { return userId; }
    public String getFullName() { return fullName; }
    public String getEmail() { return email; }
    public Role getRole() { return role; }
    public boolean isVerified() { return isVerified; }
    public String getMessage() { return message; }
}