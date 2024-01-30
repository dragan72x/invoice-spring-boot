package com.nonya.invoice.config;

import com.nonya.invoice.jwt.CustomJwt;
import com.nonya.invoice.jwt.CustomJwtConverter;
import com.nonya.invoice.security.CustomOrganizationFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.convert.converter.Converter;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.web.authentication.BearerTokenAuthenticationFilter;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

//@Configuration
//@EnableWebSecurity
//@EnableMethodSecurity
//public class SecurityConfig {
//
//    @Bean
//    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
//        http.cors(Customizer.withDefaults())
//            .authorizeHttpRequests(authorize -> authorize
////                .anyRequest().authenticated()
//                .anyRequest().permitAll()
//
//            )
//            .oauth2ResourceServer((oauth2) -> oauth2.jwt(
//                jwt -> jwt.jwtAuthenticationConverter(customJwtConverter())
//            ))
//
//            .addFilterBefore(new CustomOrganizationFilter(), UsernamePasswordAuthenticationFilter.class);
//        return http.build();
//    }
//
//    @Bean
//    public Converter<Jwt, CustomJwt> customJwtConverter() {
//        return new CustomJwtConverter();
//    }
//}

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .cors(Customizer.withDefaults())
            .authorizeHttpRequests(authorize -> authorize
                .anyRequest().authenticated()
            )
            .oauth2ResourceServer(oauth2 -> oauth2.jwt(
                jwt -> jwt.jwtAuthenticationConverter(customJwtConverter())
            ));

        // Adding CustomOrganizationFilter after BearerTokenAuthenticationFilter
        http.addFilterAfter(new CustomOrganizationFilter(), BearerTokenAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public Converter<Jwt, CustomJwt> customJwtConverter() {
        return new CustomJwtConverter();
    }
}
