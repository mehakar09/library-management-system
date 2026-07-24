package com.library.library_management.Service;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtFilter extends OncePerRequestFilter {

    @Autowired
    private JwtService jwtService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        String authHeader = request.getHeader("Authorization");
        String token = null;
        String username = null;

        try {
            if (authHeader != null && authHeader.startsWith("Bearer ")) {
                token = authHeader.substring(7);
                if (jwtService.validateToken(token)) {
                    username = jwtService.extractUsername(token);
                    request.setAttribute("userId", jwtService.extractUserId(token));
                    request.setAttribute("role", jwtService.extractRole(token));
                    request.setAttribute("username", username);
                }
            }
        } catch (Exception e) {
            logger.error("JWT Token validation failed", e);
        }

        filterChain.doFilter(request, response);
    }
}