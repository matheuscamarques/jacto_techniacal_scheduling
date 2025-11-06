package br.com.jacto.auth_service.controller;

import br.com.jacto.auth_service.dto.LoginRequestDto;
import br.com.jacto.auth_service.dto.LoginResponseDto;
import br.com.jacto.auth_service.dto.RegisterRequestDto;
import br.com.jacto.auth_service.service.JwtService;
import br.com.jacto.auth_service.service.UserService;
import br.com.jacto.common.dto.UserDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
@Slf4j
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<UserDTO> register(@RequestBody @Valid RegisterRequestDto registerRequestDto) {
        log.info("Received request to register user: {}", registerRequestDto.getUsername());
        UserDTO createdUser = userService.createUser(registerRequestDto);
        return ResponseEntity.ok(createdUser);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@RequestBody @Valid LoginRequestDto loginRequestDto) {
        log.info("Login attempt for user: {}", loginRequestDto.getUsername());
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequestDto.getUsername(), loginRequestDto.getPassword()));

        final String token = jwtService.generateToken(authentication);

        return ResponseEntity.ok(new LoginResponseDto(token));
    }


}
