package com.hospital.config;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;
import java.io.IOException;

@Component
public class CustomSuccessHandler implements AuthenticationSuccessHandler {

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request,
                                        HttpServletResponse response,
                                        Authentication authentication) throws IOException, ServletException {

        String role = authentication.getAuthorities().stream()
                .findFirst()
                .map(a -> a.getAuthority())
                .orElse("ROLE_USER");

        System.out.println("=== DEBUG: User Role Detected ===> " + role);

        String redirectUrl = "/dashboard";   // default

        if (role.contains("ADMIN") || role.contains("STAFF")) {
            redirectUrl = "/admin/dashboard";
        } 
        else if (role.contains("DOCTOR")) {
            redirectUrl = "/doctor/dashboard";
        } 
        else if (role.contains("LAB")) {
            redirectUrl = "/lab/dashboard";
        } 
        else if (role.contains("PHARMACY") || role.contains("PHARMACIST")) {   // ← Added this
            redirectUrl = "/pharmacy/dashboard";
        }

        System.out.println("=== DEBUG: Redirecting to ===> " + redirectUrl);
        response.sendRedirect(redirectUrl);
    }
}