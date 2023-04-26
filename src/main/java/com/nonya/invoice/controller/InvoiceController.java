package com.nonya.invoice.controller;

import com.nonya.invoice.dto.CustomerDto;
import com.nonya.invoice.dto.InvoiceDto;
import com.nonya.invoice.dto.InvoiceRequestDto;
import com.nonya.invoice.dto.User;
import com.nonya.invoice.dto.UserDetailsRequestModel;
import com.nonya.invoice.service.InvoiceService;
import io.swagger.annotations.Api;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequestMapping("/invoices")
@RestController
@Slf4j
@Api("invoices")
public class InvoiceController {

    @Autowired
    InvoiceService invoiceService;

    @GetMapping()
    public List<InvoiceDto> getSlash() {
        return invoiceService.getAll();
    }
    @GetMapping("latest")
    public InvoiceDto getLatest() {
        return invoiceService.getLatest();
    }

//    @PostMapping(
////            consumes = {MediaType.APPLICATION_JSON_VALUE}
//            consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE}
////            consumes="application/json"
//    )
    @PostMapping(
            consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE}
    )
    public void save(@RequestBody InvoiceRequestDto requestModel) {
        System.out.print(" ");
        System.out.print(requestModel);
    }

    @PostMapping( value = "working",
            consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE}
    )
    public void working(@RequestBody UserDetailsRequestModel requestModel) {
        System.out.print(" ");
        System.out.print(requestModel);
    }
//    @PostMapping
//    public void save(@RequestBody Map<String, Object> payload) {
////        ObjectMapper objectMapper = new ObjectMapper();
////       Object obj = objectMapper.readValue(payload);
//        System.out.print(payload);
//    }
}