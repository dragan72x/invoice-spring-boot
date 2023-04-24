package com.nonya.invoice.controller;

import com.nonya.invoice.dto.InvoiceDto;
import com.nonya.invoice.service.InvoiceService;
import io.swagger.annotations.Api;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequestMapping("/invoices")
@RestController
@Slf4j
@Api("invoices")
@CrossOrigin(maxAge = 3600)
public class InvoiceController {

    @Autowired
    InvoiceService invoiceService;

    @GetMapping()
    public List<InvoiceDto> getSlash() {
        return invoiceService.getAll();
    }
    @GetMapping("latest")
    @CrossOrigin(origins = "http://localhost:3000")
    public InvoiceDto getLatest() {
        return invoiceService.getLatest();
    }
}