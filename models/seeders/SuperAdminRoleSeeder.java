package dev.sule.template.models.seeders;

import dev.sule.template.models.entities.authorization.Permission;
import dev.sule.template.models.entities.authorization.Role;
import dev.sule.template.models.enums.definitions.StatusEnum;
import dev.sule.template.repositories.authorization.PermissionRepository;
import dev.sule.template.repositories.authorization.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;
import java.util.stream.Collectors;

@Component
@Order(2)
@RequiredArgsConstructor
public class SuperAdminRoleSeeder implements CommandLineRunner {

    public static final String SUPER_ADMIN = "Super Admin";

    private final RoleRepository roleRepository;
    private final PermissionRepository permissionRepository;

    @Override
    @Transactional
    public void run(String... args) {
        Set<Permission> permissions = permissionRepository.findAllByStatus(StatusEnum.ACTIVE)
                .stream()
                .collect(Collectors.toSet());

        roleRepository.findByName(SUPER_ADMIN)
                .ifPresentOrElse(
                        role -> {
                            role.setPermissions(permissions);
                            role.setStatus(StatusEnum.ACTIVE);
                            roleRepository.save(role);
                        },
                        () -> {
                            Role role = Role.builder()
                                    .name(SUPER_ADMIN)
                                    .status(StatusEnum.ACTIVE)
                                    .permissions(permissions)
                                    .build();
                            roleRepository.save(role);
                        }
                );
    }
}
