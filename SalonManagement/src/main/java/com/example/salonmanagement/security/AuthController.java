package com.example.salonmanagement.security;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserRepository repo;
    private final JwtService jwtService;
    private final PasswordEncoder encoder;

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody UserEntity user) {
        user.setPassword(encoder.encode(user.getPassword()));
        repo.save(user);
        return ResponseEntity.ok("✅ User registered successfully!");
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody UserEntity user) {
        UserEntity existing = repo.findByEmail(user.getEmail())
                .orElseThrow(() -> new RuntimeException("❌ User not found"));

        if (!encoder.matches(user.getPassword(), existing.getPassword())) {
            return ResponseEntity.badRequest().body("❌ Invalid credentials");
        }

        String token = jwtService.generateToken(existing.getEmail());
        return ResponseEntity.ok(token);
    }
}
