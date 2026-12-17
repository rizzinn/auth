package com.login.auth.controller;

import com.login.auth.dto.request.UserRequestDTO;
import com.login.auth.dto.response.UserResponseDTO;
import com.login.auth.entity.User;
import com.login.auth.security.CustomUserDetails;
import com.login.auth.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<UserResponseDTO> create(@Validated @RequestBody UserRequestDTO dto) {
        UserResponseDTO response = userService.create(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping
    public ResponseEntity<List<UserResponseDTO>> findAll() {
        List<UserResponseDTO> response = userService.findAll();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{publicId}")
    public ResponseEntity<UserResponseDTO> findAll(@PathVariable UUID publicId) {
        UserResponseDTO response = userService.findByPublicId(publicId);

        return ResponseEntity.ok(response);
    }

    @PutMapping("/update/me")
    public ResponseEntity<UserResponseDTO> updateYourself (
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @RequestBody UserRequestDTO request
            ) {
        UserResponseDTO response = userService.updateYourself(
                userDetails.getId(),
                request
        );

        return ResponseEntity.ok(response);
    }
}
