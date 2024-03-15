package com.nonya.invoice.controller;

import com.nonya.invoice.dto.InvoiceDto;
import com.nonya.invoice.dto.InvoiceRequestDto;
import com.nonya.invoice.service.InvoiceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.Arrays;
import java.util.List;

@RequestMapping("/orgs/{org}/invoices")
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
            tags = {"Invoice"},
            responses = {
                    @ApiResponse(description = "Success", responseCode = "200", content = @Content(mediaType = "application/json", schema = @Schema(implementation = InvoiceDto.class))),
                    @ApiResponse(description = "Not found", responseCode = "404", content = @Content),
                    @ApiResponse(description = "Internal error", responseCode = "500", content = @Content)
            }
    )

    public List<InvoiceDto> getByFilter(
            @Parameter(in = ParameterIn.QUERY, description = "Gets invoices by filter, no filter specified ==> get all invoices, latest ==> newest invoice,", schema = @Schema(name = "state", required = false, defaultValue = "", allowableValues = {"latest", ""}))
            @PathVariable("org") String org,
            @RequestParam(value = "state", required = false) String state
            ) {
        System.out.print(" ");
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "User not authenticated");
        }
//        var jwt = (CustomJwt) SecurityContextHolder.getContext().getAuthentication();
//        String username = jwt.getUserName(); // Extract the username

        if (state == null) {
            return invoiceService.getAll();
        } else {
//            String org = "test";
            InvoiceDto dto = invoiceService.getLatest(org);
            InvoiceDto[] arr = {dto};
            return Arrays.stream(arr).toList();
        }
    }

//    @GetMapping("latest")
//    @CrossOrigin
//    public InvoiceDto getLatest() {
//        return invoiceService.getLatest();
//    }

    @PostMapping(consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
    public void save(@RequestBody InvoiceRequestDto requestModel) {
        System.out.print(" ");
        System.out.print(requestModel);
        invoiceService.saveInvoice(requestModel);
    }

//    @PostMapping(value="save2", consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
//    public void save2(@RequestBody InvoiceRequestDto requestModel) {
//        System.out.print(" ");
//        System.out.print(requestModel);
//        invoiceService.saveInvoice(requestModel);
//    }
}
