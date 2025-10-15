package dev.sule.template.models.entities.authorization;

import com.fasterxml.jackson.annotation.JsonIgnore;
import dev.sule.template.models.entities.BaseEntity;
import dev.sule.template.models.entities.user.User;
import dev.sule.template.models.enums.definitions.StatusEnum;
import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

@Entity
@Builder
@Getter
@Setter
@RequiredArgsConstructor
@AllArgsConstructor
@Table(name = "roles")
public class Role extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="name")
    private String name;

    @Column(name="status")
    private StatusEnum status;

    @ManyToMany(mappedBy = "roles")
    @JsonIgnore
    private Set<User> users;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "role_permissions",
            joinColumns = @JoinColumn(name = "role_id"),
            inverseJoinColumns = @JoinColumn(name = "permission_id")
    )
    @JsonIgnore
    private Set<Permission> permissions;

    @JsonIgnore
    @Column(name="remarks")
    private String remarks;
}