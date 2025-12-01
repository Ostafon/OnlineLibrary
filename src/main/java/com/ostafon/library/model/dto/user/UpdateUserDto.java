package com.ostafon.library.model.dto.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;

public class UpdateUserDto {

    @Email
    private String email;

    @Size(min = 2)
    private String fullName;

    @Size(min = 6, message = "Минимальная длина пароля — 6 символов")
    private String newPassword;

    public UpdateUserDto() {
    }

    public @Email String getEmail() {
        return this.email;
    }

    public @Size(min = 2) String getFullName() {
        return this.fullName;
    }

    public @Size(min = 6, message = "Минимальная длина пароля — 6 символов") String getNewPassword() {
        return this.newPassword;
    }

    public void setEmail(@Email String email) {
        this.email = email;
    }

    public void setFullName(@Size(min = 2) String fullName) {
        this.fullName = fullName;
    }

    public void setNewPassword(@Size(min = 6, message = "Минимальная длина пароля — 6 символов") String newPassword) {
        this.newPassword = newPassword;
    }

    public boolean equals(final Object o) {
        if (o == this) return true;
        if (!(o instanceof UpdateUserDto)) return false;
        final UpdateUserDto other = (UpdateUserDto) o;
        if (!other.canEqual((Object) this)) return false;
        final Object this$email = this.getEmail();
        final Object other$email = other.getEmail();
        if (this$email == null ? other$email != null : !this$email.equals(other$email)) return false;
        final Object this$fullName = this.getFullName();
        final Object other$fullName = other.getFullName();
        if (this$fullName == null ? other$fullName != null : !this$fullName.equals(other$fullName)) return false;
        final Object this$newPassword = this.getNewPassword();
        final Object other$newPassword = other.getNewPassword();
        if (this$newPassword == null ? other$newPassword != null : !this$newPassword.equals(other$newPassword))
            return false;
        return true;
    }

    protected boolean canEqual(final Object other) {
        return other instanceof UpdateUserDto;
    }

    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $email = this.getEmail();
        result = result * PRIME + ($email == null ? 43 : $email.hashCode());
        final Object $fullName = this.getFullName();
        result = result * PRIME + ($fullName == null ? 43 : $fullName.hashCode());
        final Object $newPassword = this.getNewPassword();
        result = result * PRIME + ($newPassword == null ? 43 : $newPassword.hashCode());
        return result;
    }

    public String toString() {
        return "UpdateUserDto(email=" + this.getEmail() + ", fullName=" + this.getFullName() + ", newPassword=" + this.getNewPassword() + ")";
    }
}
