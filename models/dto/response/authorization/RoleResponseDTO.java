// RoleResponseDTO.java
package dev.sule.template.models.dto.response.authorization;

import dev.sule.template.models.enums.definitions.StatusEnum;
import lombok.*;

import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RoleResponseDTO {
    private Long id;
    private String name;
    private StatusEnum status;
    private Set<PermissionResponseDTO> permissions;
    //private String remarks;
}
