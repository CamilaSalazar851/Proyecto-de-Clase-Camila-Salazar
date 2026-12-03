package com.taskflow.api.controller;

import com.taskflow.api.dto.AuthResponseDTO;
import com.taskflow.api.dto.LoginRequestDTO;
import com.taskflow.api.security.JwtProvider;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@Tag(name = "Autenticación", description = "Inicio de sesion y tokens JWT")
public class AuthController {
    private final JwtProvider jwtProvider;
    private final UserDetailsService users;
    private final PasswordEncoder encoder;

    public AuthController(JwtProvider jwtProvider, UserDetailsService users, PasswordEncoder encoder) {
        this.jwtProvider = jwtProvider;
        this.users = users;
        this.encoder = encoder;
    }

    @PostMapping("/login")
    @Operation(summary = "Iniciar sesion")
    public ResponseEntity<AuthResponseDTO> login(@Valid @RequestBody LoginRequestDTO login) {
        try {
            UserDetails user = users.loadUserByUsername(login.username());
            if (encoder.matches(login.password(), user.getPassword())) {
                String role = user.getAuthorities().iterator().next().getAuthority();
                return ResponseEntity.ok(new AuthResponseDTO(
                        jwtProvider.generateToken(user.getUsername()), "Bearer", role));
            }
        } catch (UsernameNotFoundException ignored) {
            // mismo 401 para no revelar si el usuario existe
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
    }
}
