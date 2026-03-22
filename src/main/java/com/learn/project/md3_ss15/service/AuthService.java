package com.learn.project.md3_ss15.service;

import com.learn.project.md3_ss15.exception.DataExistException;
import com.learn.project.md3_ss15.model.dto.LoginFormDTO;
import com.learn.project.md3_ss15.model.dto.RegisterFormDTO;
import com.learn.project.md3_ss15.model.entity.Role;
import com.learn.project.md3_ss15.model.entity.RoleName;
import com.learn.project.md3_ss15.model.entity.User;
import com.learn.project.md3_ss15.model.response.JwtResponse;
import com.learn.project.md3_ss15.repository.RoleRepository;
import com.learn.project.md3_ss15.repository.UserRepository;
import com.learn.project.md3_ss15.security.jwt.JwtProvider;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class AuthService {
    private final UserRepository userRepository;
    private final AuthenticationManager authenticationManager;
    private final PasswordEncoder passwordEncoder;
    private final JwtProvider jwtProvider;
    private final RoleRepository roleRepository;
    private final ModelMapper modelMapper;


    public void register(RegisterFormDTO dto) {
        log.info("Bắt đầu quá trình đăng ký cho email: {}", dto.getEmail());

        if (userRepository.existsByEmail(dto.getEmail())) {
            log.warn("Đăng ký thất bại: Email {} đã tồn tại", dto.getEmail());
            throw new DataExistException("Email đã tồn tại!");
        }
        try {
            User user = modelMapper.map(dto, User.class);
            user.setPassword(passwordEncoder.encode(dto.getPassword()));
            user.setRoles(mapRoles(dto.getRoles()));
            userRepository.save(user);
            log.info("Lưu người dùng mới vào database thành công");
        } catch (Exception e) {
            log.error("Lỗi hệ thống khi lưu User: {}", e.getMessage());
            throw e;
        }
    }

    public JwtResponse login(LoginFormDTO dto) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(dto.getEmail(), dto.getPassword())
        );

        User user = userRepository.findByEmail(dto.getEmail()).orElseThrow();

        JwtResponse response = modelMapper.map(user, JwtResponse.class);
        response.setAccessToken(jwtProvider.generateAccessToken(user.getEmail()));
        response.setRefreshToken(jwtProvider.generateRefreshToken(user.getEmail()));

        response.setRoles(user.getRoles().stream()
                .map(role -> role.getRoleName().name())
                .collect(Collectors.toSet()));

        return response;
    }

    private Set<Role> mapRoles(List<String> roleStrings) {
        if (roleStrings == null || roleStrings.isEmpty()) {
            return Set.of(roleRepository.findByRoleName(RoleName.ROLE_USER).orElseThrow());
        }
        return roleStrings.stream()
                .map(r -> {
                    String roleName = r.startsWith("ROLE_") ? r.toUpperCase() : "ROLE_" + r.toUpperCase();
                    return roleRepository.findByRoleName(RoleName.valueOf(roleName))
                            .orElseThrow(() -> new RuntimeException("Quyền " + r + " không tồn tại"));
                })
                .collect(Collectors.toSet());
    }
}
