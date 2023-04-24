package com.nonya.invoice.controller;

import com.nonya.invoice.dto.ContractDto;
import com.nonya.invoice.service.ContractService;
import io.swagger.annotations.Api;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController()
@RequestMapping("contracts")
@Slf4j
@Api("Contract")
@CrossOrigin(origins = "http://localhost:3000", maxAge = 3600)
//@CrossOrigin(maxAge = 3600)
public class ContractController {
    @Autowired
    ContractService service;

    @GetMapping("")
    public List<ContractDto> get() {
        return service.getAll();
    }
    @GetMapping("latest")
    public List<ContractDto> getLatest() {
        return service.getAll();
    }
}
