package dev.sule.template.models.entities.authorization;

import com.fasterxml.jackson.annotation.JsonBackReference;
import dev.sule.template.models.entities.BaseEntity;
import dev.sule.template.models.enums.definitions.StatusEnum;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Entity
@Table(name = "permissions")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Permission extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="name")
    private String name;

    @Column(name="status")
    private StatusEnum status;

    @Column(name="group_name")
    private String groupName;

    @Column(name="remarks")
    private String remarks;

    @ManyToMany(mappedBy = "permissions")
    @JsonBackReference("role-permission")
    private Set<Role> roles;

}