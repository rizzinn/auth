package com.login.auth.controller.authentication;

import com.login.auth.dto.authentication.LoginRequestDTO;
import com.login.auth.dto.request.UserRequestDTO;
import com.login.auth.dto.response.UserResponseDTO;
import com.login.auth.service.UserService;
import com.login.auth.service.authentication.AuthenticationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthenticationController {

    private final AuthenticationService authenticationService;
    private final UserService userService;

    public AuthenticationController(AuthenticationService authenticationService, UserService userService) {
        this.authenticationService = authenticationService;
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponseDTO> register(@RequestBody UserRequestDTO requestDTO) {
        UserResponseDTO response = userService.create(requestDTO);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequestDTO requestDTO) {
        authenticationService.login(requestDTO);

        return ResponseEntity.ok("Login feito com sucesso");
    }

}
