package dev.sule.template.models.dto.response.user;

import dev.sule.template.models.dto.response.authorization.RoleResponseDTO;
import dev.sule.template.models.entities.authorization.Role;
import dev.sule.template.models.enums.definitions.StatusEnum;
import lombok.*;

import java.time.LocalDateTime;
import java.util.Set;

import dev.sule.template.models.enums.definitions.StatusEnum;
import lombok.*;

import java.time.LocalDateTime;
import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserResponseDTO {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private LocalDateTime phoneVerifiedAt;
    private StatusEnum status;
    private Set<RoleResponseDTO> roles;
}
