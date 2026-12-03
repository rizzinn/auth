package com.login.auth.service;

import com.login.auth.entity.User;
import com.login.auth.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional
    public User create(User user) {
        User newUser = new User(
                user.getUsername(),
                user.getPassword()
        );

        User response = userRepository.save(newUser);

        return response;
    }
}
