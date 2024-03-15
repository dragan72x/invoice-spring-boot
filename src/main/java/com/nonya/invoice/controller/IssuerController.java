package com.nonya.invoice.controller;

import com.nonya.invoice.dto.IssuerDto;
import com.nonya.invoice.service.IssuerService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequestMapping("/orgs/{orgId}/issuers")
@RestController
@Slf4j
public class IssuerController {

    @Autowired
    IssuerService issuerService;

    @GetMapping("")
    public List<IssuerDto> getAll() {
        return issuerService.getAll();
    }

    @GetMapping("/{id}")
    public IssuerDto get(@PathVariable("id") Long id) {
        var hej =  issuerService.get(id);
        return hej;
    }
}

