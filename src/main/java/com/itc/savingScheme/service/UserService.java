package com.itc.savingScheme.service;

import com.itc.savingScheme.dto.UserLoginRequest;
import com.itc.savingScheme.dto.UserRegistrationRequest;

/**
 * UserService interface provides methods for user registration and authentication.
 */
public interface UserService {
    /**
     * Registers a new user with the provided details.
     *
     * @param userRegistrationRequest the registration request containing user details
     * @return a message indicating success or failure
     */
    String registerUser(UserRegistrationRequest userRegistrationRequest);

    /**
     * Authenticates a user with the provided credentials.
     *
     * @param userLoginRequest the login request containing username and password
     * @return a message indicating success or failure
     */
    String authenticateUser(UserLoginRequest userLoginRequest);

}
