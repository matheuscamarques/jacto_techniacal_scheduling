package br.com.jacto.auth_service.service;

import br.com.jacto.auth_service.dto.RegisterRequestDto;
import br.com.jacto.auth_service.entity.User;
import br.com.jacto.auth_service.events.UserEventPublisher;
import br.com.jacto.auth_service.repository.UserRepository;
import br.com.jacto.common.dto.UserDTO;
import br.com.jacto.common.events.UserCreatedEvent;
import br.com.jacto.common.util.TraceIdContext;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;

@Service
public class UserService implements UserDetailsService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final UserEventPublisher userEventPublisher;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder, @Lazy JwtService jwtService, UserEventPublisher userEventPublisher) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.userEventPublisher = userEventPublisher;
    }

    @Transactional
    public UserDTO createUser(RegisterRequestDto registerRequestDto) {
        if (userRepository.findByEmail(registerRequestDto.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Email already exists");
        }
        String roleName = "ROLE_" + registerRequestDto.getUserType();

        User user = new User();
        user.setName(registerRequestDto.getUsername());
        user.setEmail(registerRequestDto.getEmail());
        user.setPassword(passwordEncoder.encode(registerRequestDto.getPassword()));
        user.setRoles(Set.of(roleName));
        User savedUser = userRepository.save(user);

        // Publica o evento de criação de usuário
        userEventPublisher.publishUserCreatedEvent(new UserCreatedEvent(savedUser.getId(), savedUser.getName(), savedUser.getEmail(), registerRequestDto.getUserType(), TraceIdContext.getTraceId()));

        return new UserDTO(
                savedUser.getId(),
                savedUser.getName(),
                savedUser.getRoles());
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + email));

        return new org.springframework.security.core.userdetails.User(user.getEmail(), user.getPassword(), user.getAuthorities());
    }

    public UserDTO validateTokenAndGetUser(String token) {
        UserDetails userDetails = jwtService.validateTokenAndGetUserDetails(token);
        User user = userRepository.findByEmail(userDetails.getUsername())
                .orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + userDetails.getUsername()));

        return new UserDTO(
                user.getId(),
                user.getName(),
                user.getRoles()
        );
    }
}