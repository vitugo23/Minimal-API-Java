package com.api.demo.controller;

import com.api.demo.dto.AuthResponse;
import com.api.demo.dto.LoginRequest;
import com.api.demo.dto.RegisterRequest;
import com.api.demo.model.AppUser;
import com.api.demo.security.JwtUtil;
import com.api.demo.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;
    private final JwtUtil jwtUtil;

    public AuthController(UserService userService, JwtUtil jwtUtil) {
        this.userService = userService;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest req) {
        if (userService.findByUsername(req.username()).isPresent()) {
            return ResponseEntity.badRequest().body(Map.of("error", "User exists"));
        }
        AppUser saved = userService.register(req.username(), req.password());
        String token = jwtUtil.generateToken(saved.getUsername());
        return ResponseEntity.ok(new AuthResponse(token));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req) {
        var opt = userService.findByUsername(req.username());
        if (opt.isPresent() && userService.checkPassword(req.password(), opt.get().getPassword())) {
            String token = jwtUtil.generateToken(req.username());
            return ResponseEntity.ok(new AuthResponse(token));
        }
        return ResponseEntity.status(401).body(Map.of("error","Invalid credentials"));
    }
}
