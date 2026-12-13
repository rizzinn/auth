package com.login.auth.service;

import com.login.auth.dto.request.UserRequestDTO;
import com.login.auth.dto.response.UserResponseDTO;
import com.login.auth.entity.User;
import com.login.auth.exception.EmailExistException;
import com.login.auth.repository.UserRepository;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.ResourceAccessException;

import javax.swing.plaf.PanelUI;
import java.util.List;
import java.util.UUID;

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

        if(userRepository.existsByEmail(dto.getEmail())) {
            throw new EmailExistException("The username already exists!");
        }

        String passwordHash = passwordEncoder.encode(dto.getPassword());

        User newUser = new User(
                dto.getName(),
                dto.getEmail(),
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

    @Transactional(readOnly = true)
    public UserResponseDTO findByPublicId(UUID publicId) {
        return userRepository.findByPublicId(publicId)
                .map(UserResponseDTO::new)
                .orElseThrow(() -> new ResourceAccessException("Public ID not found"));
    }
}
