package com.learn.project.md3_ss15.controller;

import com.learn.project.md3_ss15.model.dto.UpdateRoleDTO;
import com.learn.project.md3_ss15.model.entity.User;
import com.learn.project.md3_ss15.model.response.ApiResponse;
import com.learn.project.md3_ss15.service.IUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {
    private final IUserService userService;

    @GetMapping("/me")
    public ResponseEntity<ApiResponse<User>> getMyProfile() {
        return ResponseEntity.ok(userService.getCurrentUser());
    }

    @PutMapping("/{id}/role")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<ApiResponse<User>> changeRole(@PathVariable Long id, @RequestBody UpdateRoleDTO roleDTO) {
        return ResponseEntity.ok(userService.changeUserRole(id, roleDTO.getRoles()));
    }
}
