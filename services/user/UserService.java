package dev.sule.template.services.user;

import dev.sule.template.config.exceptions.UserAlreadyExistsException;
import dev.sule.template.config.exceptions.UserNotFoundException;
import dev.sule.template.models.dto.request.user.CreateUserRequestDTO;
import dev.sule.template.models.dto.response.authorization.PermissionResponseDTO;
import dev.sule.template.models.dto.response.authorization.RoleResponseDTO;
import dev.sule.template.models.dto.response.user.UserResponseDTO;
import dev.sule.template.models.entities.authorization.Role;
import dev.sule.template.models.entities.user.User;
import dev.sule.template.models.enums.definitions.StatusEnum;
import dev.sule.template.repositories.authorization.RoleRepository;
import dev.sule.template.repositories.user.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final RoleRepository roleRepository;


    public UserResponseDTO createUser(CreateUserRequestDTO request) {
        Optional<User> existingUser = userRepository.findByEmail(request.getEmail());
        if (existingUser.isPresent()) {
            throw new UserAlreadyExistsException("User with email: "+ request.getEmail() +" already exists");
        }

        User newUser = new User();
        newUser.setFirstName(request.getFirstName());
        newUser.setLastName(request.getLastName());
        newUser.setEmail(request.getEmail());
        newUser.setPhone(request.getPhone());
        newUser.setStatus(StatusEnum.ACTIVE);

        // 🔥 Map role IDs to actual Role entities
        Set<Role> roles = request.getRoleIds().stream()
                .map(roleId -> roleRepository.findById(roleId)
                        .orElseThrow(() -> new RuntimeException("Role not found with ID: " + roleId)))
                .collect(Collectors.toSet());
        newUser.setRoles(roles);

        String encodedPassword = passwordEncoder.encode(request.getPassword());
        newUser.setPassword(encodedPassword);

        User savedUser = userRepository.save(newUser);
        return mapToResponse(savedUser);
    }


    public List<UserResponseDTO> getAllUsers(){
        List<User> users = userRepository.findAll();

        return users.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public UserResponseDTO getUserById(Long id){
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));

        return mapToResponse(user);
    }


    private UserResponseDTO mapToResponse(User user) {
        return UserResponseDTO.builder()
                .id(user.getId())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .email(user.getEmail())
                .phone(user.getPhone())
                .phoneVerifiedAt(user.getPhoneVerifiedAt())
                .status(user.getStatus())
                .roles(user.getRoles().stream().map(role ->
                        RoleResponseDTO.builder()
                                .id(role.getId())
                                .name(role.getName())
                                .status(role.getStatus())
                                //.remarks(role.getRemarks())
                                .permissions(role.getPermissions().stream().map(perm ->
                                        PermissionResponseDTO.builder()
                                                .id(perm.getId())
                                                .name(perm.getName())
                                                .status(perm.getStatus())
                                                .groupName(perm.getGroupName())
                                                //.remarks(perm.getRemarks())
                                                .build()
                                ).collect(Collectors.toSet()))
                                .build()
                ).collect(Collectors.toSet()))
                .build();
    }

}

