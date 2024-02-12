package com.nonya.invoice.controller;

import com.nonya.invoice.dto.ContractDto;
import com.nonya.invoice.service.ContractService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController()
@RequestMapping("/orgs/{orgId}/contracts")
@Slf4j
public class ContractController {
    @Autowired
    ContractService service;

    @GetMapping("")
    public List<ContractDto> get() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ContractDto getById(@PathVariable("id") Long id) {
        return service.getById(id);
    }

    @GetMapping("latest")
    public List<ContractDto> getLatest() {
        return service.getAll();
    }
}
