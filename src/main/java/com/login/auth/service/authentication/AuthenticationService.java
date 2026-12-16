package com.login.auth.service.authentication;

import com.login.auth.dto.authentication.LoginRequestDTO;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
public class AuthenticationService {

    private final AuthenticationManager authenticationManager;

    public AuthenticationService(AuthenticationManager authenticationManager) {
        this.authenticationManager = authenticationManager;
    }

    public Authentication login(LoginRequestDTO requestDTO) {
        return authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                requestDTO.email(),
                requestDTO.password()
        ));
    }
}
