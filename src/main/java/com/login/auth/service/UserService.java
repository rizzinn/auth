package com.login.auth.service;

import com.login.auth.dto.request.UserRequestDTO;
import com.login.auth.dto.response.UserResponseDTO;
import com.login.auth.entity.User;
import com.login.auth.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder
    ) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public UserResponseDTO create(UserRequestDTO dto) {

        String passwordHash = passwordEncoder.encode(dto.getPassword());

        User newUser = new User(
                dto.getName(),
                passwordHash
        );

        User response = userRepository.save(newUser);

        return new UserResponseDTO(response);
    }

    @Transactional(readOnly = true)
    public List<UserResponseDTO> findAll() {
        return userRepository.findAll().stream()
                .map(UserResponseDTO::new)
                .toList();
    }
}
