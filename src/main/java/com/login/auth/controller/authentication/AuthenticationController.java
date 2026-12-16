package com.login.auth.controller.authentication;

import com.login.auth.dto.authentication.LoginRequestDTO;
import com.login.auth.dto.authentication.LoginResponseDTO;
import com.login.auth.dto.request.UserRequestDTO;
import com.login.auth.dto.response.UserResponseDTO;
import com.login.auth.service.UserService;
import com.login.auth.service.authentication.AuthenticationService;
import com.login.auth.service.authentication.JwtService;
import io.jsonwebtoken.Jwt;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthenticationController {

    private final AuthenticationService authenticationService;
    private final UserService userService;
    private final JwtService jwtService;

    public AuthenticationController(
            AuthenticationService authenticationService,
            UserService userService,
            JwtService jwtService
    ) {
        this.authenticationService = authenticationService;
        this.userService = userService;
        this.jwtService = jwtService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponseDTO> register(@RequestBody UserRequestDTO requestDTO) {
        UserResponseDTO response = userService.create(requestDTO);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO requestDTO) {

        Authentication authentication = authenticationService.login(requestDTO);

        String token = jwtService.generateToken(authentication);

        return ResponseEntity.ok(new LoginResponseDTO(token));
    }
}
