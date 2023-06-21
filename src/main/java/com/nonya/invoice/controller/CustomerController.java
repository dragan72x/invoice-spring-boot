package com.nonya.invoice.controller;

import com.nonya.invoice.dto.ContractDto;
import com.nonya.invoice.dto.CustomerDto;
import com.nonya.invoice.service.CustomerService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController()
@RequestMapping("customers")
@Slf4j

public class CustomerController {
    @Autowired
    CustomerService customerService;
    @GetMapping("")
    public List<CustomerDto> getAll() {
        return customerService.getAll();
    }
    @GetMapping("/current")
    public CustomerDto getCurrent() {
        return customerService.getCurrent();
    }

    @GetMapping("/{id}/contract")
    public ContractDto getContrct(@PathVariable("id") Long id) {
        return customerService.getContract(id);
    }
}
