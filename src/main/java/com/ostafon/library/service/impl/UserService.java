package com.ostafon.library.service.impl;

import com.ostafon.library.model.enums.Roles;
import com.ostafon.library.model.entities.User;
import com.ostafon.library.model.dto.user.ChangeRoleDto;
import com.ostafon.library.model.dto.user.UpdateUserDto;
import com.ostafon.library.model.dto.user.UserDto;
import com.ostafon.library.repo.UserRepository;
import com.ostafon.library.service.interfaces.IUserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService implements IUserService {

    public UserService(UserRepository repo, PasswordEncoder encoder) {
        this.repo = repo;
        this.encoder = encoder;
    }

    private final UserRepository repo;
    private final PasswordEncoder encoder;

    @Override
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    public ResponseEntity<?> getCurrentUser() {
        User user = getAuthUser();
        return ResponseEntity.ok(toDto(user));
    }

    @Override
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    public ResponseEntity<?> updateUser(UpdateUserDto dto) {
        User user = getAuthUser();

        if (dto.getEmail() != null && !dto.getEmail().isBlank())
            user.setEmail(dto.getEmail());

        if (dto.getFullName() != null && !dto.getFullName().isBlank())
            user.setFullName(dto.getFullName());

        if (dto.getNewPassword() != null && !dto.getNewPassword().isBlank())
            user.setPassword(encoder.encode(dto.getNewPassword()));

        repo.save(user);
        return ResponseEntity.ok(toDto(user));
    }

    // ---------------------------------------------------------
    // ADMIN METHODS
    // ---------------------------------------------------------

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> getAllUsers() {
        List<UserDto> users = repo.findAll()
                .stream().map(this::toDto)
                .toList();

        return ResponseEntity.ok(users);
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> getUserById(Long id) {
        return repo.findById(id)
                .<ResponseEntity<?>>map(user -> ResponseEntity.ok(toDto(user)))
                .orElseGet(() -> ResponseEntity.status(404).body("User not found"));
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> changeRole(Long id, ChangeRoleDto dto) {

        Optional<User> opt = repo.findById(id);
        if (opt.isEmpty()) {
            return ResponseEntity.status(404).body("User not found");
        }

        User user = opt.get();

        try {
            user.setRole(Roles.valueOf(dto.getRole()));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Invalid role value");
        }

        repo.save(user);

        return ResponseEntity.ok(toDto(user));
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> deleteUser(Long id) {
        if (!repo.existsById(id)) {
            return ResponseEntity.status(404).body("User not found");
        }

        repo.deleteById(id);

        return ResponseEntity.ok("User deleted");
    }


    private User getAuthUser() {
        Object principal = SecurityContextHolder.getContext()
                .getAuthentication()
                .getPrincipal();

        if (principal instanceof com.ostafon.library.security.CustomUserDetails cud) {
            return cud.getUser();
        }

        throw new RuntimeException("User not authenticated");
    }


    private UserDto toDto(User u) {
        UserDto dto = new UserDto();
        dto.setId(u.getId());
        dto.setEmail(u.getEmail());
        dto.setFullName(u.getFullName());
        dto.setRole(u.getRole().name());
        return dto;
    }
}
