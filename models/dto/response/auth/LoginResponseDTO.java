package dev.sule.template.models.dto.response.auth;

import dev.sule.template.models.entities.authorization.Role;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class LoginResponseDTO {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String token;
    private List<String> roles;
    private List<String> permissions;
    private String refreshToken;
    private Long expiresIn;
}
