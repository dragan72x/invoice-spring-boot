package com.nonya.invoice.controller;

import com.nonya.invoice.dto.ContractDto;
import com.nonya.invoice.dto.CustomerDto;
import com.nonya.invoice.jwt.CustomJwt;
import com.nonya.invoice.service.CustomerService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController()
@RequestMapping("/orgs/{org}/customers")
@Slf4j
@CrossOrigin
public class CustomerController {
    @Autowired
    CustomerService customerService;

    @GetMapping("/")
    public List<CustomerDto> getAll(@PathVariable("org") String org) {
        return customerService.getAll();
    }

    @GetMapping("/current")
    public CustomerDto getCurrent(@PathVariable("org") String org) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "User not authenticated");
        }
        var jwt = (CustomJwt) SecurityContextHolder.getContext().getAuthentication();
        String username = jwt.getUserName(); // Extract the username
        return customerService.getCurrent(org, username);
    }

    @GetMapping("/{id}/contract")
    public ContractDto getContrct(@PathVariable("org") String org, @PathVariable("id") Long id) {
        return customerService.getContract(id);
    }
}
