package com.itc.savingScheme.controller;

import com.itc.savingScheme.dto.AuthResponse;
import com.itc.savingScheme.dto.UserLoginRequest;
import com.itc.savingScheme.dto.UserRegistrationRequest;
import com.itc.savingScheme.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// AuthController handles user authentication operations such as registration and login.
@RestController
@RequestMapping("/auth")
public class AuthController  {
    @Autowired
    private final UserService userService;

    // Constructor injection for UserService
    public AuthController(UserService userService) {
        this.userService = userService;
    }

    /***
     * Endpoint for user registration
     * @param request
     * @return  ResponseEntity with success message
     * This method handles user registration by validating the request and creating a new user.
     */
     @PostMapping("/register")
     public ResponseEntity<String> registerUser(@Valid @RequestBody UserRegistrationRequest request) {
         String email = userService.registerUser(request);
         return ResponseEntity.ok()
                 .body("User registered successfully with email: " + email);

     }

    /***
     * Endpoint for user login
     * @param userLoginRequest
     * @return  ResponseEntity with authentication token
     * This method handles user login by validating credentials and returning an authentication token.
     */
    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@Valid @RequestBody UserLoginRequest userLoginRequest) {
        String token = userService.authenticateUser(userLoginRequest);
        return ResponseEntity.ok()
                .body(new AuthResponse(
                        "User logged in successfully",
                        token
                ));
    }
}
