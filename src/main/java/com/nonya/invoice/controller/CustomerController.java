package com.nonya.invoice.controller;

import com.nonya.invoice.dto.ContractDto;
import com.nonya.invoice.dto.CustomerDto;
import com.nonya.invoice.jwt.CustomJwt;
import com.nonya.invoice.service.CustomerService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController()
@RequestMapping("/orgs/{orgId}/customers")
@Slf4j
@CrossOrigin
public class CustomerController {
    @Autowired
    CustomerService customerService;

    @GetMapping("/")
    public List<CustomerDto> getAll() {
        return customerService.getAll();
    }

    @GetMapping("/current")
    public CustomerDto getCurrent() {
        var jwt = (CustomJwt) SecurityContextHolder.getContext().getAuthentication();
        return customerService.getCurrent();
    }

    @GetMapping("/{id}/contract")
    public ContractDto getContrct(@PathVariable("id") Long id) {
        return customerService.getContract(id);
    }
}
