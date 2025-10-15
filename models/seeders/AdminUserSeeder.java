package dev.sule.template.models.seeders;

import dev.sule.template.models.entities.authorization.Role;
import dev.sule.template.models.entities.user.User;
import dev.sule.template.models.enums.definitions.StatusEnum;
import dev.sule.template.repositories.authorization.RoleRepository;
import dev.sule.template.repositories.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Set;

@RequiredArgsConstructor
@Order(3)
@Component
public class AdminUserSeeder implements CommandLineRunner {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    @Override
    public void run(String... args) throws Exception {
        String encodedPassword = passwordEncoder.encode("Sule1898#");
        Set<Role> roles = roleRepository.findAllByName(SuperAdminRoleSeeder.SUPER_ADMIN);
        userRepository.findByEmail("sule@sidespark.studio")
                .ifPresentOrElse(
                        user -> {
                            user.setFirstName("Suleiman");
                            user.setLastName("Osman");
                            user.setPhone("0718772203");
                            user.setPassword("0718772203");
                            user.setRoles(roles);

                            user.setPassword(encodedPassword);

                            user.setStatus(StatusEnum.ACTIVE);
                            userRepository.save(user);
                        },
                        () -> {
                            User user = User.builder()
                                    .firstName("Suleiman")
                                    .lastName("Osman")
                                    .email("sule@sidespark.studio")
                                    .phone("0718772203")
                                    .roles(roles)
                                    .password(encodedPassword)
                                    .build();
                           userRepository.save(user);
                        }
                );
    }
}
