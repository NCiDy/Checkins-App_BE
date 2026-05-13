package com.example.checkins.controller;

import com.example.checkins.dto.request.LoginRequest;
import com.example.checkins.dto.request.RegisterRequest;
import com.example.checkins.dto.response.LoginResponse;
import com.example.checkins.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService service;

    /**
     * User login API.
     *
     * @param request login request
     * @return LoginResponse
     */
    @PostMapping("/login")
    public LoginResponse login(
            @RequestBody LoginRequest request
    ) {
        return service.login(request);
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
        service.register(request);
        return ResponseEntity.ok("Register success");
    }
}
