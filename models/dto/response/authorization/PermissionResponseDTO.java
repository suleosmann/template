package dev.sule.template.models.dto.response.authorization;

import dev.sule.template.models.enums.definitions.StatusEnum;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PermissionResponseDTO {
    private Long id;
    private String name;
    private StatusEnum status;
    private String groupName;
    //private String remarks;
}
