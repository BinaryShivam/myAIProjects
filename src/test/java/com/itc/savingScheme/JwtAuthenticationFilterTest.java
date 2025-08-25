package com.itc.savingScheme;

import com.itc.savingScheme.security.CustomUserDetailsService;
import com.itc.savingScheme.security.JwtAuthenticationFilter;
import com.itc.savingScheme.security.JwtUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.userdetails.UserDetails;

import java.io.IOException;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class JwtAuthenticationFilterTest {

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @InjectMocks
    private JwtAuthenticationFilter jwtAuthenticationFilter;
    @Mock
    private JwtUtil jwtUtil;

    @Mock
    private CustomUserDetailsService userDetailsService;

    @BeforeEach
    void setUp() {
        // Initialize mocks if needed (not required with @ExtendWith)
    }

    @Test
    public void testDoFilterInternal() throws ServletException, IOException {
        FilterChain filterChain = mock(FilterChain.class);

        // Set up the Authorization header
        String token = "valid.jwt.token";
        String email = "test@example.com";
        when(request.getHeader("Authorization")).thenReturn("Bearer valid.jwt.token");

        // Mock JwtUtil behavior
        when(jwtUtil.extractEmail(token)).thenReturn(email);
        when(jwtUtil.validateToken(token, email)).thenReturn(true);

        // Mock UserDetailsService behavior
        UserDetails userDetails = mock(UserDetails.class);
        when(userDetails.getUsername()).thenReturn(email);
        when(userDetailsService.loadUserByUsername(email)).thenReturn(userDetails);

        // Call the filter method
        jwtAuthenticationFilter.doFilterInternal(request, response, filterChain);

        // Verify that the filter chain proceeds
        verify(filterChain, times(1)).doFilter(request, response);
    }
}