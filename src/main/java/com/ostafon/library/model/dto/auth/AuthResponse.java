package com.ostafon.library.model.dto.auth;

import java.time.LocalDateTime;


public class AuthResponse {
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    private Long id;
    private String token;
    private String username;
    private String role;
    private LocalDateTime expiresAt;

    public AuthResponse(Long id, String token, String username, String role, LocalDateTime expiresAt) {
        this.id = id;
        this.token = token;
        this.username = username;
        this.role = role;
        this.expiresAt = expiresAt;
    }

    public AuthResponse() {
    }

    public static AuthResponseBuilder builder() {
        return new AuthResponseBuilder();
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public LocalDateTime getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(LocalDateTime expiresAt) {
        this.expiresAt = expiresAt;
    }

    public static class AuthResponseBuilder {
        private Long id;
        private String token;
        private String username;
        private String role;
        private LocalDateTime expiresAt;

        AuthResponseBuilder() {
        }

        public AuthResponseBuilder id(Long id) {
            this.id = id;
            return this;
        }
        public AuthResponseBuilder token(String token) {
            this.token = token;
            return this;
        }

        public AuthResponseBuilder username(String username) {
            this.username = username;
            return this;
        }

        public AuthResponseBuilder role(String role) {
            this.role = role;
            return this;
        }

        public AuthResponseBuilder expiresAt(LocalDateTime expiresAt) {
            this.expiresAt = expiresAt;
            return this;
        }

        public AuthResponse build() {
            return new AuthResponse(this.id,this.token, this.username, this.role, this.expiresAt);
        }

        public String toString() {
            return "AuthResponse.AuthResponseBuilder(token=" + this.token + ", username=" + this.username + ", role=" + this.role + ", expiresAt=" + this.expiresAt + ")";
        }
    }
}