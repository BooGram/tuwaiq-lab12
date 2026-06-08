package com.example.tuwaiqlab12.Controller;

import com.example.tuwaiqlab12.Api.ApiResponse;
import com.example.tuwaiqlab12.Model.User;
import com.example.tuwaiqlab12.Service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse> register(@RequestBody @Valid User user) {
        authService.register(user);
        return ResponseEntity.status(200).body(new ApiResponse("Registered successfully."));
    }

    @GetMapping("/logout")
    public ResponseEntity<ApiResponse> logout() {
        return ResponseEntity.status(200).body(new ApiResponse("Logged out successfully."));
    }
}
