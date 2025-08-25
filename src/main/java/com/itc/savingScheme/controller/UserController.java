package com.itc.savingScheme.controller;

import com.itc.savingScheme.dto.SuggestionRequest;
import com.itc.savingScheme.service.LlmService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

// UserController handles user-related requests and integrates with the LLM service
@RestController
@RequestMapping("/user")
@SecurityRequirement(name = "BearerAuth")
public class UserController {

    private final LlmService llmService;
    @Autowired
    public UserController(LlmService llmService) {
        this.llmService = llmService;
    }

    /**
     * This endpoint returns a greeting message for the current user.
     * @param userDetails
     * @return ResponseEntity with a greeting message
     * This endpoint is secured and requires authentication.
     */
    @GetMapping("/me")
    public ResponseEntity<?> getCurrentUser(@AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.ok("Hello, " + userDetails.getUsername() + "!");
    }

    /**
     * This endpoint provides suggestions based on the user's request.
     * @param request The SuggestionRequest containing user input
     * @return ResponseEntity with suggestions
     * This endpoint is secured and requires authentication.
     */
    @PostMapping("/suggestions")
    public ResponseEntity<String> getSuggestions(@RequestBody SuggestionRequest request) {
        String response = llmService.getSuggestions(request);
        return ResponseEntity.ok(response);
    }

    /**
     * This endpoint provides chat suggestions based on the user's request.
     * @param request The request containing user input
     * @return ResponseEntity with query suggestions
     * This endpoint is secured and requires authentication.
     */
    @PostMapping("/query")
    public ResponseEntity<String> getChatSuggestions(@RequestBody String request) {
        String response = llmService.getChatSuggestions(request);
        return ResponseEntity.ok(response);
    }
}