package raf.ppantic.auth_service.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import raf.ppantic.auth_service.dto.request.CreateUserRequest;
import raf.ppantic.auth_service.dto.response.UserResponse;
import raf.ppantic.auth_service.dto.request.ValidationRequest;
import raf.ppantic.auth_service.dto.response.ValidationResponse;
import raf.ppantic.auth_service.entity.Role;
import raf.ppantic.auth_service.entity.RoleName;
import raf.ppantic.auth_service.entity.User;
import raf.ppantic.auth_service.repository.RoleRepository;
import raf.ppantic.auth_service.repository.UserRepository;
import raf.ppantic.auth_service.util.ApiKeyUtil;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public ValidationResponse validateCredentials(ValidationRequest request) {
        if (request.getApiKey() != null && !request.getApiKey().isBlank()) {
            return validateByApiKey(request.getApiKey());
        }

        if (request.getUsername() != null && !request.getUsername().isBlank()
                && request.getPassword() != null && !request.getPassword().isBlank()) {
            return validateByUsernameAndPassword(request.getUsername(), request.getPassword());
        }

        return ValidationResponse.builder()
                .valid(false)
                .roles(List.of())
                .build();
    }

    private ValidationResponse validateByApiKey(String apiKey) {
        String hashedKey = ApiKeyUtil.hashApiKey(apiKey);
        return userRepository.findByApiKey(hashedKey)
                .map(user -> ValidationResponse.builder()
                        .valid(true)
                        .username(user.getUsername())
                        .roles(user.getRoles().stream()
                                .map(role -> role.getName().name())
                                .collect(Collectors.toList()))
                        .build())
                .orElse(ValidationResponse.builder()
                        .valid(false)
                        .roles(List.of())
                        .build());
    }

    private ValidationResponse validateByUsernameAndPassword(String username, String password) {
        return userRepository.findByUsername(username)
                .filter(User::isEnabled)
                .filter(user -> passwordEncoder.matches(password, user.getPassword()))
                .map(user -> ValidationResponse.builder()
                        .valid(true)
                        .username(user.getUsername())
                        .roles(user.getRoles().stream()
                                .map(role -> role.getName().name())
                                .collect(Collectors.toList()))
                        .build())
                .orElse(ValidationResponse.builder()
                        .valid(false)
                        .roles(List.of())
                        .build());
    }

    public ValidationResponse validateApiKey(String apiKey) {
        String hashedKey = ApiKeyUtil.hashApiKey(apiKey);
        return userRepository.findByApiKey(hashedKey)
                .map(user -> ValidationResponse.builder()
                        .valid(true)
                        .username(user.getUsername())
                        .userId(user.getId())
                        .roles(user.getRoles().stream()
                                .map(role -> role.getName().name())
                                .collect(Collectors.toList()))
                        .build())
                .orElse(ValidationResponse.builder()
                        .valid(false)
                        .roles(List.of())
                        .build());
    }

    @Transactional
    public UserResponse createUser(CreateUserRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("Username already exists");
        }

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        String rawApiKey = ApiKeyUtil.generateApiKey();
        String hashedApiKey = ApiKeyUtil.hashApiKey(rawApiKey);

        User user = User.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .apiKey(hashedApiKey)
                .enabled(true)
                .build();

        List<Role> roles = request.getRoles().stream()
                .map(roleName -> roleRepository.findByName(RoleName.valueOf(roleName))
                        .orElseThrow(() -> new RuntimeException("Role not found: " + roleName)))
                .collect(Collectors.toList());

        user.getRoles().addAll(roles);

        User savedUser = userRepository.save(user);

        return UserResponse.builder()
                .id(savedUser.getId())
                .username(savedUser.getUsername())
                .email(savedUser.getEmail())
                .apiKey(rawApiKey)
                .enabled(savedUser.isEnabled())
                .roles(savedUser.getRoles().stream()
                        .map(role -> role.getName().name())
                        .collect(Collectors.toList()))
                .build();
    }

    public List<UserResponse> getAllUsers() {
        return userRepository.findAll().stream()
                .map(this::toUserResponse)
                .collect(Collectors.toList());
    }

    public UserResponse getUserById(Long id) {
        return userRepository.findById(id)
                .map(this::toUserResponse)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    private UserResponse toUserResponse(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .apiKey(null)
                .enabled(user.isEnabled())
                .roles(user.getRoles().stream()
                        .map(role -> role.getName().name())
                        .collect(Collectors.toList()))
                .build();
    }
}
