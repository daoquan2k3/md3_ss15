package com.learn.project.md3_ss15.controller;

import com.learn.project.md3_ss15.model.dto.LoginFormDTO;
import com.learn.project.md3_ss15.model.dto.RegisterFormDTO;
import com.learn.project.md3_ss15.model.response.ApiResponse;
import com.learn.project.md3_ss15.model.response.JwtResponse;
import com.learn.project.md3_ss15.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterFormDTO registerForm) {
        authService.register(registerForm);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Đăng ký thành công"));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginFormDTO loginForm) {
        return ResponseEntity.ok(ApiResponse.success(authService.login(loginForm)));
    }
}
