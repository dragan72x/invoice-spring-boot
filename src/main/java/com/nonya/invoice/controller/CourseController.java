package com.nonya.invoice.controller;

import com.nonya.invoice.dto.IssuerDto;
import com.nonya.invoice.service.IssuerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class CourseController {

    @Autowired
    IssuerService issuerService;


    @GetMapping("/courses")
    public List<IssuerDto> getAll() {
        return issuerService.getAll();
    }

    @GetMapping("/courses/{id}")
    public List<IssuerDto> getById() {
        return issuerService.getAll();
    }
}
