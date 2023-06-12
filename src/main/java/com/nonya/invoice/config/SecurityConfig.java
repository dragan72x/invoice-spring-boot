package com.nonya.invoice.config;

import com.nimbusds.jose.shaded.gson.internal.LinkedTreeMap;
import com.nonya.invoice.security.JwtAuthConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.convert.converter.Converter;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Configuration
@EnableWebSecurity
@EnableWebMvc
public class SecurityConfig {
    public static final String TEACHER = "teacher";
    public static final String STUDENT = "student";
    private final JwtAuthConverter jwtAuthConverter;

    public SecurityConfig(JwtAuthConverter jwtAuthConverter) {
        this.jwtAuthConverter = jwtAuthConverter;
    }
//    @Bean
//    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//        http
//            .authorizeHttpRequests((authz) -> authz
//                .mvcMatchers("/admin/**").hasRole("ADMIN")
//                .anyRequest().authenticated()
//            );
//        return http.build();
//    }

    //    @Bean
//    SecurityFilterChain securityFilterChain(HttpSecurity http, HandlerMappingIntrospector introspector) throws Exception {
//        MvcRequestMatcher.Builder mvcMatcherBuilder = new MvcRequestMatcher.Builder(introspector).servletPath("/path");
//        http
//            .authorizeHttpRequests((authz) -> authz
//                .requestMatchers(mvcMatcherBuilder.pattern("/admin")).hasRole("ADMIN")
//                .requestMatchers(mvcMatcherBuilder.pattern("/user")).hasRole("USER")
//                .anyRequest().authenticated()
//            );
//        return http.build();
//    }

    @Bean
    public JwtAuthenticationConverter jwtAuthenticationConverterForKeycloak() {
        Converter<Jwt, Collection<GrantedAuthority>> jwtGrantedAuthoritiesConverter = jwt -> {
            Map<String, Object> resourceAccess = jwt.getClaim("resource_access");
            Object client = resourceAccess.get("course-management");
            LinkedTreeMap<String, List<String>> clientRoleMap = (LinkedTreeMap<String, List<String>>) client;
            List<String> clientRoles = new ArrayList<>(clientRoleMap.get("roles"));
            return clientRoles.stream()
                .map(SimpleGrantedAuthority::new)
                .collect(Collectors.toList());
        };
        JwtAuthenticationConverter jwtAuthenticationConverter = new JwtAuthenticationConverter();
        jwtAuthenticationConverter.setJwtGrantedAuthoritiesConverter(jwtGrantedAuthoritiesConverter);
        return jwtAuthenticationConverter;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
//            .securityMatcher("/**")
//            .securityMatchers((matchers) -> matchers
//                .requestMatchers(antMatcher("/**"))
//            )
//            .csrf((csrf) -> csrf
//                .ignoringRequestMatchers("/no-csrf")
//            )
//            .cors().and().csrf().disable()
            .authorizeHttpRequests(authorize -> authorize
//                WORKING
//                    .requestMatchers(HttpMethod.GET, "/courses", "/courses/**").permitAll()
//                  END
                    .requestMatchers(HttpMethod.GET, "/courses", "/courses/**").hasAnyRole("student")
//                    .requestMatchers(HttpMethod.GET, "/courses", "/courses/**").hasAnyAuthority("student", "SCOPE_student" )
//                    .requestMatchers(HttpMethod.GET, "/courses", "/courses/**").hasAnyAuthority("student", "SCOPE_student" )

//                .requestMatchers("/courses/**").hasRole("student")
//                .requestMatchers("/courses/**").hasRole(STUDENT)
//                    .requestMatchers("/courses/**").permitAll()
//                    .requestMatchers(HttpMethod.GET, "/courses", "/courses/**").hasAnyRole(TEACHER, STUDENT)
//                    .requestMatchers("/courses/**").hasAnyAuthority("SCOPE_student")
//                    .requestMatchers("/courses**", "/courses/**").hasAnyRole(TEACHER, STUDENT)
//                    .requestMatchers(antMatcher("/courses/**")).hasRole("student")
//                    .requestMatchers("/courses/**").hasAnyRole(TEACHER, STUDENT)
                    .anyRequest().authenticated()
            )
            .oauth2ResourceServer((oauth2) -> oauth2
                .jwt(Customizer.withDefaults())
            );
//              WORKS TO KEEP FOR FUTURE REFERENCES
//            .oauth2ResourceServer(oauth2 -> oauth2
//                .jwt(jwt -> jwt
////                        .decoder(jwtAuthConverter);
//                    .jwkSetUri(jwks_uri)
////                    .jwtAuthenticationConverter(jwtAuthenticationConverterForKeycloak())
////                    .jwtAuthenticationConverter(jwtAuthenticationConverter)
////                    .jwtAuthenticationConverter(jwtAuthenticationConverter())
////                    .jwtAuthenticationConverter(OAuth2ResourceServerConfigurer::jwt)
//                )
//            );
        return http.build();
    }
//
//    @Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//        http
//            .securityMatcher("/api/**")
//            .authorizeHttpRequests(authorize -> authorize
//                    .requestMatchers(HttpMethod.GET, "/actuator/**").permitAll()
////                .requestMatchers(HttpMethod.GET, "/courses", "/courses/**").permitAll()
//                    .requestMatchers(HttpMethod.GET, "/courses", "/courses/**").hasAnyRole(TEACHER, STUDENT)
//
//                    .requestMatchers(HttpMethod.POST, "/courses", "/courses/**").hasRole(TEACHER)
////                .requestMatchers("/user/**").hasRole("USER")
////                .requestMatchers("/admin/**").hasRole("ADMIN")
//
////                .requestMatchers("/user/**").hasRole("USER")
////                .requestMatchers("/admin/**").hasRole("ADMIN")
//                    .anyRequest().authenticated()
//            )
//            .formLogin(withDefaults());
//        return http.build();
//    }
//    @Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//            .requestMatchers(HttpMethod.GET, "/test/anonymous", "/test/anonymous/**").permitAll()
//            .requestMatchers(HttpMethod.GET, "/test/admin", "/test/admin/**").hasRole(ADMIN)
//            .requestMatchers(HttpMethod.GET, "/test/user").hasAnyRole(ADMIN, USER)
//            .anyRequest().authenticated();
//        http.oauth2ResourceServer()
//            .jwt()
//            .jwtAuthenticationConverter(jwtAuthConverter);
//        http.sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS);
//        return http.build();
//    }
}
