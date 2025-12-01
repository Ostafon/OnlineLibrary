package com.ostafon.library.model.dto.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;


public class RegisterRequest {
    @NotBlank(message = "Username is required")
    @Size(min = 3, max = 30, message = "Username must be between 3 and 30 characters")
    private String username;

    @NotBlank(message = "Email is required")
    @Email(message = "Email must be valid")
    private String email;

    @NotBlank(message = "Password is required")
    @Size(min = 4, max = 30, message = "Password must be between 4 and 30 characters")
    private String password;

    public RegisterRequest(@NotBlank(message = "Username is required") @Size(min = 3, max = 30, message = "Username must be between 3 and 30 characters") String username, @NotBlank(message = "Email is required") @Email(message = "Email must be valid") String email, @NotBlank(message = "Password is required") @Size(min = 4, max = 30, message = "Password must be between 4 and 30 characters") String password) {
        this.username = username;
        this.email = email;
        this.password = password;
    }

    public @NotBlank(message = "Username is required") @Size(min = 3, max = 30, message = "Username must be between 3 and 30 characters") String getUsername() {
        return this.username;
    }

    public @NotBlank(message = "Email is required") @Email(message = "Email must be valid") String getEmail() {
        return this.email;
    }

    public @NotBlank(message = "Password is required") @Size(min = 4, max = 30, message = "Password must be between 4 and 30 characters") String getPassword() {
        return this.password;
    }

    public void setUsername(@NotBlank(message = "Username is required") @Size(min = 3, max = 30, message = "Username must be between 3 and 30 characters") String username) {
        this.username = username;
    }

    public void setEmail(@NotBlank(message = "Email is required") @Email(message = "Email must be valid") String email) {
        this.email = email;
    }

    public void setPassword(@NotBlank(message = "Password is required") @Size(min = 4, max = 30, message = "Password must be between 4 and 30 characters") String password) {
        this.password = password;
    }
}
