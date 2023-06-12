package com.nonya.invoice.config;

import com.nonya.invoice.security.JwtAuthConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

import static org.springframework.security.config.Customizer.withDefaults;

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
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests()
            .requestMatchers(HttpMethod.GET, "/actuator/**").permitAll()
//                .requestMatchers(HttpMethod.GET, "/courses", "/courses/**").permitAll()
//                .requestMatchers("/courses/**").permitAll()
//            .requestMatchers(HttpMethod.GET, "/courses", "/courses/**").hasAnyRole(TEACHER, STUDENT)
            .requestMatchers("/courses", "/courses/**").hasAnyRole(TEACHER, STUDENT)
            .requestMatchers(HttpMethod.POST, "/courses", "/courses/**").hasRole(TEACHER)
            .anyRequest().authenticated();
        http.oauth2ResourceServer()
            .jwt().jwtAuthenticationConverter(jwtAuthConverter);
        http.sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS);
        http.cors().and().csrf().disable();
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
