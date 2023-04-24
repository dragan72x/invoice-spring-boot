package com.nonya.invoice.controller;

import com.nonya.invoice.dto.CustomerDto;
import com.nonya.invoice.service.CustomerService;
import io.swagger.annotations.Api;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController()
//@CrossOrigin(origins = "http://localhost:3000", maxAge = 3600)
@RequestMapping("customers")
@Slf4j
@Api("customer")
@CrossOrigin(
        // Access-Control-Allow-Origin
        origins = { "*" },

        // Alternative to origins that supports more flexible originpatterns.
        // Please, see CorsConfiguration.setAllowedOriginPatterns(List)for details.
        // originPatterns = { "" },

        // Access-Control-Allow-Credentials
        allowCredentials = "false",

        // Access-Control-Allow-Headers
        allowedHeaders = { "*" },

        // Access-Control-Expose-Headers
        exposedHeaders = { "*" },

        // Access-Control-Max-Age
        maxAge = 60 * 30,

        // Access-Control-Allow-Methods
        methods = {RequestMethod.GET, RequestMethod.DELETE, RequestMethod.POST, RequestMethod.PUT}
)
public class CustomerController {

    @Autowired
    CustomerService customerService;

    @GetMapping("")
    @CrossOrigin(
            // Access-Control-Allow-Origin
            origins = { "*" },

            // Alternative to origins that supports more flexible originpatterns.
            // Please, see CorsConfiguration.setAllowedOriginPatterns(List)for details.
            // originPatterns = { "" },

            // Access-Control-Allow-Credentials
            allowCredentials = "false",

            // Access-Control-Allow-Headers
            allowedHeaders = { "*" },

            // Access-Control-Expose-Headers
            exposedHeaders = { "*" },

            // Access-Control-Max-Age
            maxAge = 60 * 30,

            // Access-Control-Allow-Methods
            methods = {RequestMethod.GET, RequestMethod.DELETE, RequestMethod.POST, RequestMethod.PUT}
    )
    public List<CustomerDto> getSlash() {
        return customerService.get();
    }
}
