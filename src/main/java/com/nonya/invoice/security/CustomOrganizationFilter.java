package com.nonya.invoice.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

public class CustomOrganizationFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
        throws ServletException, IOException {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.getPrincipal() instanceof Jwt) {
            Jwt jwt = (Jwt) authentication.getPrincipal();
            List<String> userGroups = (List<String>) jwt.getClaims().getOrDefault("groups", List.of());

            // Extract the organization ID from the URL
            String path = request.getRequestURI();
            String[] parts = path.split("/");
            // Assuming the organization ID is the second segment in the path
            if (parts.length > 1) {
                String orgId = parts[1];

                if (!userGroups.contains(orgId)) {
                    // User does not have access to this organization
                    response.sendError(HttpServletResponse.SC_FORBIDDEN, "Access Denied");
                    return;
                }
            }
        }

        filterChain.doFilter(request, response);
    }
}
