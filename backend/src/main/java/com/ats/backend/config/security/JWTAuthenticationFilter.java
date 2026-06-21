package com.ats.backend.security;

import com.ats.backend.config.jwt.JWTService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
public class JWTAuthenticationFilter extends OncePerRequestFilter {

    private final JWTService jwtService;

    public JWTAuthenticationFilter(JWTService jwtService) {
        this.jwtService = jwtService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        System.out.println("==================================");
        System.out.println("JWT FILTER HIT");
        System.out.println("PATH : " + request.getServletPath());
        System.out.println("METHOD : " + request.getMethod());
        System.out.println("AUTH HEADER : " + request.getHeader("Authorization"));
        System.out.println("CONTENT TYPE : " + request.getContentType());
        System.out.println("==================================");

        String authHeader = request.getHeader("Authorization");

        if (authHeader != null && authHeader.startsWith("Bearer ")) {

            try {

                String token = authHeader.substring(7);

                if (jwtService.isTokenValid(token)) {

                    String email = jwtService.extractUsername(token);

                    UsernamePasswordAuthenticationToken authentication =
                            new UsernamePasswordAuthenticationToken(
                                    email,
                                    null,
                                    List.of(new SimpleGrantedAuthority("ROLE_USER"))
                            );

                    SecurityContextHolder.getContext().setAuthentication(authentication);

                    System.out.println("JWT VALID");
                } else {
                    System.out.println("JWT INVALID");
                }

            } catch (Exception e) {
                System.out.println("JWT ERROR : " + e.getMessage());
            }
        } else {
            System.out.println("NO AUTH HEADER");
        }

        filterChain.doFilter(request, response);
    }
}