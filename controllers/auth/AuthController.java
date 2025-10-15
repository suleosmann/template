package dev.sule.template.controllers.auth;

import dev.sule.template.models.dto.request.auth.LoginRequestDTO;
import dev.sule.template.models.dto.request.user.CreateUserRequestDTO;
import dev.sule.template.models.dto.response.auth.LoginResponseDTO;
import dev.sule.template.models.dto.response.common.ApiResponse;
import dev.sule.template.models.dto.response.user.UserResponseDTO;
import dev.sule.template.services.auth.AuthService;
import dev.sule.template.services.user.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<UserResponseDTO>> createUser(@RequestBody CreateUserRequestDTO request) {
        UserResponseDTO user = userService.createUser(request);
        return ResponseEntity.ok(ApiResponse.success("User created successfully", user));
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponseDTO>> login(@RequestBody LoginRequestDTO request) {
        LoginResponseDTO response = authService.login(request);
        return ResponseEntity.ok(ApiResponse.success("Login successful", response));
    }
}