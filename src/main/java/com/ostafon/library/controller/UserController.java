package com.ostafon.library.controller;

import com.ostafon.library.model.dto.user.ChangeRoleDto;
import com.ostafon.library.model.dto.user.UpdateUserDto;
import com.ostafon.library.service.impl.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @GetMapping("/me")
    public ResponseEntity<?> getProfile() {
        return service.getCurrentUser();
    }

    @PatchMapping("/me")
    public ResponseEntity<?> update(@Valid @RequestBody UpdateUserDto dto) {
        return service.updateUser(dto);
    }


    @GetMapping
    public ResponseEntity<?> getAll() {
        return service.getAllUsers();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        return service.getUserById(id);
    }

    @PatchMapping("/{id}/role")
    public ResponseEntity<?> changeRole(@PathVariable Long id, @RequestBody ChangeRoleDto dto) {
        return service.changeRole(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        return service.deleteUser(id);
    }
}
