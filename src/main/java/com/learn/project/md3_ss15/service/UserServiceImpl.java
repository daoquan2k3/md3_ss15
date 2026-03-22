package com.learn.project.md3_ss15.service;

import com.learn.project.md3_ss15.exception.ResourceNotFoundException;
import com.learn.project.md3_ss15.model.entity.Role;
import com.learn.project.md3_ss15.model.entity.RoleName;
import com.learn.project.md3_ss15.model.entity.User;
import com.learn.project.md3_ss15.model.response.ApiResponse;
import com.learn.project.md3_ss15.repository.RoleRepository;
import com.learn.project.md3_ss15.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements IUserService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    @Override
    public ApiResponse<User> getCurrentUser() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Phiên đăng nhập không hợp lệ"));
        return new ApiResponse<>(200, "Thông tin cá nhân", user);
    }

    @Override
    public ApiResponse<User> changeUserRole(Long userId, Set<String> roleNames) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy người dùng ID: " + userId));

        log.info("ADMIN đang thay đổi quyền cho User ID: {} sang {}", userId, roleNames);

        Set<Role> newRoles = roleNames.stream()
                .map(name -> {
                    String formattedName = name.startsWith("ROLE_") ? name.toUpperCase() : "ROLE_" + name.toUpperCase();
                    return roleRepository.findByRoleName(RoleName.valueOf(formattedName))
                            .orElseThrow(() -> new RuntimeException("Quyền " + name + " không tồn tại trong hệ thống"));
                })
                .collect(Collectors.toSet());

        user.setRoles(newRoles);
        return new ApiResponse<>(200, "Cập nhật quyền thành công", userRepository.save(user));
    }
}
