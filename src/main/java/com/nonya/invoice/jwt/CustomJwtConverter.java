package com.nonya.invoice.jwt;

import org.springframework.core.convert.converter.Converter;
import org.springframework.lang.NonNull;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class CustomJwtConverter implements Converter<Jwt, CustomJwt> {

    @Override
    public CustomJwt convert(@NonNull Jwt jwt) {
        // Extract claims and authorities as neededd4
        Collection<GrantedAuthority> authorities = extractAuthorities(jwt);

//        Collection<GrantedAuthority> roleAuth = extractAuth(jwt);
        // You can also map other information from the Jwt to the custom token
        var customJwt = new CustomJwt(jwt, authorities);
        customJwt.setFirstname(jwt.getClaimAsString("given_name"));
        customJwt.setLastname(jwt.getClaimAsString("family_name"));
        customJwt.setUserName(jwt.getClaimAsString("preferred_username"));

        List<String> groups = jwt.getClaim("groups");

        if (groups != null) {
            String cleanedGroups = groups.stream()
                    .map(group -> group.replace("/", "")) // Remove slashes from each group
                    .collect(Collectors.joining(", ")); // Join them with a comma or any delimiter you prefer

            customJwt.setOrg(cleanedGroups);
        }

        return customJwt;
    }

    private Collection<GrantedAuthority> extractAuthorities(Jwt jwt) {
        var authorities = new ArrayList<GrantedAuthority>();

        // ... your logic to extract and map the claims to GrantedAuthority ...
        var realm_access = jwt.getClaimAsMap("realm_access");
        if (realm_access != null && realm_access.get("roles") != null) {
            var roles = realm_access.get("roles");
            if (roles instanceof List l) {
                l.forEach(role ->
                        authorities.add(new SimpleGrantedAuthority("ROLE_" + role))
                );
            }
        }

        // Extracting roles from resource_access
        Map<String, Object> resourceAccess = jwt.getClaimAsMap("resource_access");
        if (resourceAccess != null && resourceAccess.containsKey("invoice-client")) {
            Map<String, Object> invoiceClient = (Map<String, Object>) resourceAccess.get("invoice-client");
            List<String> roles = (List<String>) invoiceClient.get("roles");
            if (roles != null) {
                authorities.addAll(roles.stream()
                        .map(role -> new SimpleGrantedAuthority("ROLE_" + role.toUpperCase()))
                        .collect(Collectors.toList())); // Collecting as List
            }
        }

        // Extracting groups
        List<String> groups = jwt.getClaim("groups");
        if (groups != null) {
            authorities.addAll(groups.stream()
                    .map(group -> new SimpleGrantedAuthority("GROUP_" + group.toUpperCase()))
                    .collect(Collectors.toList())); // Collecting as List
        }

        return authorities;
    }
//    public Collection<GrantedAuthority> extractAuth(Jwt jwt) {
//        List<GrantedAuthority> authorities = new ArrayList<>();
//
//        // Extracting roles from resource_access
//        Map<String, Object> resourceAccess = jwt.getClaimAsMap("resource_access");
//        if (resourceAccess != null && resourceAccess.containsKey("invoice-client")) {
//            Map<String, Object> invoiceClient = (Map<String, Object>) resourceAccess.get("invoice-client");
//            List<String> roles = (List<String>) invoiceClient.get("roles");
//            if (roles != null) {
//                authorities.addAll(roles.stream()
//                        .map(role -> new SimpleGrantedAuthority("ROLE_" + role.toUpperCase()))
//                        .collect(Collectors.toList())); // Collecting as List
//            }
//        }
//
//        // Extracting groups
//        List<String> groups = jwt.getClaim("groups");
//        if (groups != null) {
//            authorities.addAll(groups.stream()
//                    .map(group -> new SimpleGrantedAuthority("GROUP_" + group.toUpperCase()))
//                    .collect(Collectors.toList())); // Collecting as List
//        }
//
//        return authorities;
//    }
//    public Collection<GrantedAuthority> extractAuth(Jwt jwt) {
//        Set<GrantedAuthority> grantedAuthorities = new HashSet<>();
//
//        // Extracting roles from resource_access
//        Map<String, Object> resourceAccess = jwt.getClaimAsMap("resource_access");
//        if (resourceAccess.containsKey("invoice-client")) {
//            Map<String, Object> invoiceClient = (Map<String, Object>) resourceAccess.get("invoice-client");
//            List<String> roles = (List<String>) invoiceClient.get("roles");
//            if (roles != null) {
//                grantedAuthorities.addAll(roles.stream()
//                    .map(role -> new SimpleGrantedAuthority("ROLE_" + role.toUpperCase()))
//                    .collect(Collectors.toSet()));
//            }
//        }
//
//        // Extracting groups
//        List<String> groups = jwt.getClaim("groups");
//        if (groups != null) {
//            grantedAuthorities.addAll(groups.stream()
//                .map(group -> new SimpleGrantedAuthority("GROUP_" + group.toUpperCase()))
//                .collect(Collectors.toSet()));
//        }
//
//        return grantedAuthorities;
//    }
}