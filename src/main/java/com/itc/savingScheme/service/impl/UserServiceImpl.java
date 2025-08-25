package com.itc.savingScheme.service.impl;

import com.itc.savingScheme.dto.UserLoginRequest;
import com.itc.savingScheme.dto.UserRegistrationRequest;
import com.itc.savingScheme.model.User;
import com.itc.savingScheme.repository.UserRepository;
import com.itc.savingScheme.security.JwtUtil;
import com.itc.savingScheme.service.UserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

/**
 * UserServiceImpl provides the implementation of UserService interface.
 * It handles user registration and authentication.
 */
@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    private final JwtUtil jwtUtil;

    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    /**
     * Registers a new user with the provided registration request.
     *
     * @param request the user registration request containing name, email, and password
     * @return the email of the registered user
     * @throws RuntimeException if a user with the same email already exists
     */
    @Override
    public String registerUser(UserRegistrationRequest request) {
        if (!userRepository.findByEmail(request.getEmail()).isEmpty()) {
            throw new RuntimeException("User already registered with email: "+ request.getEmail());
        }

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole("USER"); // default role

        return userRepository.save(user).getEmail();
    }

    /**
     * Authenticates a user with the provided login request.
     *
     * @param request the user login request containing email and password
     * @return JWT token if authentication is successful
     * @throws RuntimeException if the email or password is invalid
     */
    @Override
    public String authenticateUser(UserLoginRequest request) {
        // Implementation for user authentication
        return userRepository.findByEmail(request.getEmail())
                .filter(user -> passwordEncoder.matches(request.getPassword(), user.getPassword()))
                .map(user -> jwtUtil.generateToken(user.getEmail()))
                .orElseThrow(() -> new RuntimeException("Invalid email or password"));
    }
}
