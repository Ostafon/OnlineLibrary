package com.ostafon.library.service.interfaces;

import com.ostafon.library.model.dto.user.ChangeRoleDto;
import com.ostafon.library.model.dto.user.UpdateUserDto;
import org.springframework.http.ResponseEntity;

public interface IUserService {
    ResponseEntity<?> getCurrentUser();
    ResponseEntity<?> updateUser(UpdateUserDto dto);

    // Admin
    ResponseEntity<?> getAllUsers();
    ResponseEntity<?> getUserById(Long id);
    ResponseEntity<?> changeRole(Long id, ChangeRoleDto dto);
    ResponseEntity<?> deleteUser(Long id);
}
