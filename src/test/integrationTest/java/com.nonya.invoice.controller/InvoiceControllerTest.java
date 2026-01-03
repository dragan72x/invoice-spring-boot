package com.nonya.invoice.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.nonya.invoice.config.SecurityConfig;
import com.nonya.invoice.dto.request.InvoiceRequestDto;
import com.nonya.invoice.service.InvoiceService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import static org.springframework.security.test.web.servlet.setup.SecurityMockMvcConfigurers.springSecurity;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@WebMvcTest(InvoiceController.class)
//@Import(TestConfig.class)
@Import(SecurityConfig.class)
public class InvoiceControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private InvoiceService invoiceService;

    @MockBean
    private JwtDecoder jwtDecoder; // If you use JwtDecoder in your security config

    @Autowired
    private WebApplicationContext context;

    @BeforeEach
    public void setup() {
        List<String> roles = List.of("ROLE_DEFAULT-ROLES-INVOICE", "ROLE_OFFLINE_ACCESS", "ROLE_UMA_AUTHORIZATION", "ROLE_INVOICE-WRITER");
        List<String> groups = List.of("Xpertico AB");  // Trimmed and cleaned group name

        Jwt jwt = Jwt.withTokenValue("token")
                .header("alg", "none")
                .claim("groups", List.of("/Xpertico AB")) // Actual group format
                .claim("preferred_username", "xpert")
                .build();

        Collection<GrantedAuthority> authorities = new ArrayList<>();
        roles.forEach(role -> authorities.add(new SimpleGrantedAuthority(role)));
        groups.forEach(group -> authorities.add(new SimpleGrantedAuthority("GROUP_" + group.toUpperCase())));

        JwtAuthenticationToken authToken = new JwtAuthenticationToken(jwt, authorities);
        SecurityContext securityContext = SecurityContextHolder.createEmptyContext();
        securityContext.setAuthentication(authToken);
        SecurityContextHolder.setContext(securityContext);

        mockMvc = MockMvcBuilders
                .webAppContextSetup(context)
                .apply(springSecurity())
                .build();
    }



    @Test
    public void testSaveInvoice() throws Exception {
        InvoiceRequestDto requestDto = new InvoiceRequestDto();
        ObjectMapper objectMapper = new ObjectMapper();
        String requestDtoJson = objectMapper.writeValueAsString(requestDto);

        mockMvc.perform(post("/orgs/valid-group/invoices")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestDtoJson))
                .andExpect(status().isOk());
    }
}

//@Import(TestConfig.class)
//@WebMvcTest(InvoiceController.class) // Specify the controller under test
////@ComponentScan(basePackages = {"com.nonya.invoice"})
//public class InvoiceControllerTest {
//
//    @Autowired
//    private MockMvc mockMvc;
//
//    @MockBean
//    private InvoiceService invoiceService; // Mock the service layer used by your controller
//
//
//    @MockBean
//    private ContractService contractService;
//
//    // Set up MockMvc with Spring Security integration
//    @Autowired
//    private WebApplicationContext context;
////    @BeforeEach
////    public void setup() {
////        Jwt jwt = Jwt.withTokenValue("token")
////                .header("alg", "none")
////                .claim("groups", List.of("/valid-group"))
////                .claim("preferred_username", "testuser")
////                .claim("given_name", "John")
////                .claim("family_name", "Doe")
////                .build();
////
////        // Mock the JwtConverter if necessary
////        CustomJwt customJwt = new CustomJwt(jwt, Collections.emptyList());
////        customJwt.setFirstname("John");
////        customJwt.setLastname("Doe");
////        customJwt.setUserName("testuser");
////
////        Collection<GrantedAuthority> authorities = List.of(new SimpleGrantedAuthority("ROLE_USER"), new SimpleGrantedAuthority("GROUP_VALID-GROUP"));
////
////        JwtAuthenticationToken authToken = new JwtAuthenticationToken(jwt, authorities);
////        SecurityContext securityContext = SecurityContextHolder.createEmptyContext();
////        securityContext.setAuthentication(authToken);
////        SecurityContextHolder.setContext(securityContext);
////
////        mockMvc = MockMvcBuilders
////                .webAppContextSetup(context)
////                .apply(springSecurity())
////                .build();
////    }
////    @BeforeEach
////    public void setup() {
////        List<String> roles = List.of("ROLE_USER", "ROLE_ADMIN");  // Example roles
////        List<String> groups = List.of("valid-group");
////
////        Jwt jwt = Jwt.withTokenValue("token")
////                .header("alg", "none")
////                .claim("groups", groups)
////                .claim("preferred_username", "testuser")
////                .claim("given_name", "John")
////                .claim("family_name", "Doe")
////                .build();
////
////        Collection<GrantedAuthority> authorities = roles.stream()
////                .map(SimpleGrantedAuthority::new)
////                .collect(Collectors.toList());
////
////        JwtAuthenticationToken authToken = new JwtAuthenticationToken(jwt, authorities);
////        SecurityContext securityContext = SecurityContextHolder.createEmptyContext();
////        securityContext.setAuthentication(authToken);
////        SecurityContextHolder.setContext(securityContext);
////
////        mockMvc = MockMvcBuilders
////                .webAppContextSetup(context)
////                .apply(springSecurity())
////                .build();
////    }
////
////    @Test
////    @WithMockUser(username = "user", authorities = {"ROLE_USER"})
////    public void testSaveInvoice() throws Exception {
////        InvoiceRequestDto requestDto = new InvoiceRequestDto();
////        ObjectMapper objectMapper = new ObjectMapper();
////        String requestDtoJson = objectMapper.writeValueAsString(requestDto);
////
////        mockMvc.perform(post("/orgs/{org}/invoices", "valid-group")
////                        .contentType(MediaType.APPLICATION_JSON)
////                        .content(requestDtoJson))
////                .andExpect(status().isOk());
////    }
//
//}
//
