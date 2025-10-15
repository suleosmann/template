package dev.sule.template.services.auth;

import dev.sule.template.config.exceptions.UserNotFoundException;
import dev.sule.template.config.security.JWTService;
import dev.sule.template.models.dto.request.auth.LoginRequestDTO;
import dev.sule.template.models.dto.response.auth.LoginResponseDTO;
import dev.sule.template.models.entities.authorization.Permission;
import dev.sule.template.models.entities.authorization.Role;
import dev.sule.template.models.entities.user.User;
import dev.sule.template.repositories.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final AuthenticationManager authenticationManager;
    private final JWTService jwtService;
    private final UserRepository userRepository;

    public LoginResponseDTO login(LoginRequestDTO request){
        try{
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
            );

            User user = userRepository.findByEmail(request.getEmail())
                    .orElseThrow(()-> new UserNotFoundException(request.getEmail()));

            String token = jwtService.generateToken(user.getEmail());
            Long expiresIn = jwtService.getTokenExpiry();

            // Collect role names
            List<String> roleNames = user.getRoles().stream()
                    .map(Role::getName)
                    .collect(Collectors.toList());

            // Collect permission names - avoid deep object traversal
            List<String> permissionNames = user.getRoles().stream()
                    .flatMap(role -> role.getPermissions() != null ? role.getPermissions().stream() : Stream.empty())
                    .map(Permission::getName)
                    .distinct()
                    .collect(Collectors.toList());

            return LoginResponseDTO.builder()
                    .id(user.getId())
                    .firstName(user.getFirstName())
                    .lastName(user.getLastName())
                    .email(user.getEmail())
                    .roles(roleNames)
                    .permissions(permissionNames)
                    .token(token)
                    .expiresIn(expiresIn)
                    .build();

        }catch (AuthenticationException exception){
            throw new RuntimeException("Invalid email or password");
        }
    }
}