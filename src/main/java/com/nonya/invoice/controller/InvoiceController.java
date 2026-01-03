package com.nonya.invoice.controller;

import com.nonya.invoice.dto.InvoiceDto;
import com.nonya.invoice.dto.request.InvoiceRequestDto;
import com.nonya.invoice.dto.response.TemplateResponseDto;
import com.nonya.invoice.jwt.CustomJwt;
import com.nonya.invoice.service.InvoiceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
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
    private static String isUserAuthenticated() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "User not authenticated");
        }
        var jwt = (CustomJwt) SecurityContextHolder.getContext().getAuthentication();
        String username = jwt.getUserName(); // Extract the username
        return username;
    }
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
        isUserAuthenticated();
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

    @GetMapping("template")
    @CrossOrigin
//    public List<InvoiceDto>  getTemplate(@PathVariable("org") String org) {
//    public InvoiceDto  getTemplate(@PathVariable("org") String org) {
    public TemplateResponseDto  getTemplate(@PathVariable("org") String org) {
        String username = isUserAuthenticated();
        TemplateResponseDto templateResponseDto = invoiceService.getTemplate(org, username);
//        InvoiceDto[] arr = {dto};
//        TemplateResponseDto templateResponseDto = new TemplateResponseDto();
//        templateResponseDto.setInvoiceDto(dto);
//        return Arrays.stream(arr).toList();
        return templateResponseDto;
    }


    @PreAuthorize("hasRole('USER') and hasAuthority('GROUP_' + #orgId)")
    @PostMapping(consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
    public ResponseEntity<?> save(@Valid @RequestBody InvoiceRequestDto requestModel) {
        System.out.print(" ");
        System.out.print(requestModel);
        if (!requestModel.isValid()) {
            return ResponseEntity.badRequest().body("Invalid invoice calculation.");
        }
        // Ensuring values are not null before processing
        if (requestModel.getSubtotal() == null || requestModel.getTotal() == null || requestModel.getVat() == null) {
            return ResponseEntity.badRequest().body("Subtotal, total, or VAT cannot be null.");
        }
        invoiceService.saveInvoice(requestModel);
        return ResponseEntity.ok().build();
    }

//    @PostMapping(value="save2", consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
//    public void save2(@RequestBody InvoiceRequestDto requestModel) {
//        System.out.print(" ");
//        System.out.print(requestModel);
//        invoiceService.saveInvoice(requestModel);
//    }
}
