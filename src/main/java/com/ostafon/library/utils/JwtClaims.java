package com.ostafon.library.utils;

import java.time.LocalDateTime;

public class JwtClaims {
    private String username;
    private String role;
    private LocalDateTime issuedAt;
    private LocalDateTime expiresAt;

    public JwtClaims(String username, String role, LocalDateTime issuedAt, LocalDateTime expiresAt) {
        this.username = username;
        this.role = role;
        this.issuedAt = issuedAt;
        this.expiresAt = expiresAt;
    }

    public JwtClaims() {
    }

    public static JwtClaimsBuilder builder() {
        return new JwtClaimsBuilder();
    }

    public String getUsername() {
        return this.username;
    }

    public String getRole() {
        return this.role;
    }

    public LocalDateTime getIssuedAt() {
        return this.issuedAt;
    }

    public LocalDateTime getExpiresAt() {
        return this.expiresAt;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public void setIssuedAt(LocalDateTime issuedAt) {
        this.issuedAt = issuedAt;
    }

    public void setExpiresAt(LocalDateTime expiresAt) {
        this.expiresAt = expiresAt;
    }

    public boolean equals(final Object o) {
        if (o == this) return true;
        if (!(o instanceof JwtClaims)) return false;
        final JwtClaims other = (JwtClaims) o;
        if (!other.canEqual((Object) this)) return false;
        final Object this$username = this.getUsername();
        final Object other$username = other.getUsername();
        if (this$username == null ? other$username != null : !this$username.equals(other$username)) return false;
        final Object this$role = this.getRole();
        final Object other$role = other.getRole();
        if (this$role == null ? other$role != null : !this$role.equals(other$role)) return false;
        final Object this$issuedAt = this.getIssuedAt();
        final Object other$issuedAt = other.getIssuedAt();
        if (this$issuedAt == null ? other$issuedAt != null : !this$issuedAt.equals(other$issuedAt)) return false;
        final Object this$expiresAt = this.getExpiresAt();
        final Object other$expiresAt = other.getExpiresAt();
        if (this$expiresAt == null ? other$expiresAt != null : !this$expiresAt.equals(other$expiresAt)) return false;
        return true;
    }

    protected boolean canEqual(final Object other) {
        return other instanceof JwtClaims;
    }

    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $username = this.getUsername();
        result = result * PRIME + ($username == null ? 43 : $username.hashCode());
        final Object $role = this.getRole();
        result = result * PRIME + ($role == null ? 43 : $role.hashCode());
        final Object $issuedAt = this.getIssuedAt();
        result = result * PRIME + ($issuedAt == null ? 43 : $issuedAt.hashCode());
        final Object $expiresAt = this.getExpiresAt();
        result = result * PRIME + ($expiresAt == null ? 43 : $expiresAt.hashCode());
        return result;
    }

    public String toString() {
        return "JwtClaims(username=" + this.getUsername() + ", role=" + this.getRole() + ", issuedAt=" + this.getIssuedAt() + ", expiresAt=" + this.getExpiresAt() + ")";
    }

    public static class JwtClaimsBuilder {
        private String username;
        private String role;
        private LocalDateTime issuedAt;
        private LocalDateTime expiresAt;

        JwtClaimsBuilder() {
        }

        public JwtClaimsBuilder username(String username) {
            this.username = username;
            return this;
        }

        public JwtClaimsBuilder role(String role) {
            this.role = role;
            return this;
        }

        public JwtClaimsBuilder issuedAt(LocalDateTime issuedAt) {
            this.issuedAt = issuedAt;
            return this;
        }

        public JwtClaimsBuilder expiresAt(LocalDateTime expiresAt) {
            this.expiresAt = expiresAt;
            return this;
        }

        public JwtClaims build() {
            return new JwtClaims(this.username, this.role, this.issuedAt, this.expiresAt);
        }

        public String toString() {
            return "JwtClaims.JwtClaimsBuilder(username=" + this.username + ", role=" + this.role + ", issuedAt=" + this.issuedAt + ", expiresAt=" + this.expiresAt + ")";
        }
    }
}
