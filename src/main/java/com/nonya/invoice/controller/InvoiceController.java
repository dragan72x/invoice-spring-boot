package com.nonya.invoice.controller;

import com.nonya.invoice.dao.entity.Contract;
import com.nonya.invoice.dao.entity.Invoice;
import com.nonya.invoice.dto.InvoiceDto;
import com.nonya.invoice.dto.InvoiceRequestDto;
import com.nonya.invoice.service.InvoiceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.Explode;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springdoc.core.annotations.RouterOperation;
import org.springdoc.core.annotations.RouterOperations;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RequestMapping("/invoices")
@RestController
@Slf4j
@CrossOrigin
public class InvoiceController {

    @Autowired
    InvoiceService invoiceService;

    @GetMapping()
    @CrossOrigin
    @Operation(
            summary = "Get invoices",
            description = "Get all invoices or filter them by state",
            tags = { "Invoice" },
            responses = {
                    @ApiResponse(
                            description = "Success",
                            responseCode = "200",
                            content = @Content(mediaType = "application/json",
                                    array = @ArraySchema(schema = @Schema(implementation = InvoiceDto.class)),
                                    schema = @Schema(implementation = InvoiceDto.class))
                    ),
                    @ApiResponse(description = "Not found", responseCode = "404", content = @Content),
                    @ApiResponse(description = "Internal error", responseCode = "500", content = @Content)
            }
    )
    public List<InvoiceDto> getByFilter(
            @Parameter(in = ParameterIn.QUERY,description = "Gets invoices by filter, no filter specified ==> get all invoices, latest ==> newest invoice,", schema = @Schema(name = "state", required = false, defaultValue = "", allowableValues = {"latest", ""}))
            @RequestParam(value = "state", required=false)  String state) {
        System.out.print(" ");
       if ( state == null){
           return invoiceService.getAll();
       } else {
           InvoiceDto dto = invoiceService.getLatest();
           InvoiceDto [] arr = {dto};
           return Arrays.stream(arr).toList();
       }
    }

    @GetMapping("latest")
    @CrossOrigin
    public InvoiceDto getLatest() {
        return invoiceService.getLatest();
    }


    @PostMapping(
            consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE}
    )
    public void save(@RequestBody InvoiceRequestDto requestModel) {
        System.out.print(" ");
        System.out.print(requestModel);
        invoiceService.saveInvoice(requestModel);
    }
}
