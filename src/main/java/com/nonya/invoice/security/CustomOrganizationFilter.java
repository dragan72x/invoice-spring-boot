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
import java.util.stream.Collectors;

import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
// Other imports remain the same
public class CustomOrganizationFilter extends OncePerRequestFilter {



    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.getPrincipal() instanceof Jwt) {
            Jwt jwt = (Jwt) authentication.getPrincipal();
            List<String> userGroups = (List<String>) jwt.getClaims().getOrDefault("groups", List.of());
            userGroups = userGroups.stream()
                    .map(s -> s.replaceFirst("^/", ""))
                    .collect(Collectors.toList());

            String path = request.getRequestURI();
            String[] parts = path.split("/");
            // Make sure you are using the correct index based on your URL path structure
            if (parts.length > 2) { // Adjusted to index 2 if orgId is the third segment
                String orgIdEncoded = parts[2]; // Assuming orgId is the third segment
                // Decode the orgId
                String orgId = URLDecoder.decode(orgIdEncoded, StandardCharsets.UTF_8.name());

                if (!userGroups.contains(orgId)) {
                    response.sendError(HttpServletResponse.SC_FORBIDDEN, "Access Denied");
                    return;
                }
            }
        }

        filterChain.doFilter(request, response);
    }
}
