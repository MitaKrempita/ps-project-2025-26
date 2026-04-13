package raf.ppantic.auth_service.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import raf.ppantic.auth_service.dto.request.CreateUserRequest;
import raf.ppantic.auth_service.dto.request.ValidationRequest;
import raf.ppantic.auth_service.dto.response.UserResponse;
import raf.ppantic.auth_service.dto.response.ValidationResponse;
import raf.ppantic.auth_service.service.AuthService;

import java.util.List;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@Valid @RequestBody CreateUserRequest request) {
        UserResponse response = authService.createUser(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/validate")
    public ResponseEntity<ValidationResponse> validate(@RequestBody ValidationRequest request) {
        return ResponseEntity.ok(authService.validateCredentials(request));
    }

    @GetMapping("/validate-key")
    public ResponseEntity<ValidationResponse> validateKey(
            @RequestHeader("X-API-KEY") String apiKey) {
        return ResponseEntity.ok(authService.validateApiKey(apiKey));
    }


    @GetMapping("/users")
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        return ResponseEntity.ok(authService.getAllUsers());
    }

    @GetMapping("/users/{id}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable Long id) {
        return ResponseEntity.ok(authService.getUserById(id));
    }
}
