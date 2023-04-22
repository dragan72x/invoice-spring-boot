package com.nonya.invoice.controller;

import com.nonya.invoice.dto.IssuerDto;
import com.nonya.invoice.service.IssuerService;
import io.swagger.annotations.Api;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequestMapping("/issuer")
@RestController
@Slf4j
@Api("issuer")
public class IssuerController {
    @Autowired
    IssuerService issuerService;
    @GetMapping("/all")
    public List<IssuerDto> getSlash() {
        return issuerService.getIssuers();
    }

}