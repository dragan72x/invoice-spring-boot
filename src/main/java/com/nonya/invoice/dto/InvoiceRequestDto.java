package com.nonya.invoice.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.sql.Date;
import java.time.LocalDate;

//import java.util.Date;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class InvoiceRequestDto {
    private Long id;

//    @JsonProperty("invoiceDate")
//    private LocalDate created;

    @JsonProperty("invoiceDueDate")
    private Date due;

    @JsonProperty("executedDate")
    private Date executed;

    @JsonProperty("customer")
    private CustomerDto customerDto;

    @JsonProperty("contract")
    private ContractDto contractDto;

    @JsonProperty("issuer")
    private IssuerDto issuerDto;

    @JsonProperty("invoiceItems")
    private InvoiceItemDTO invoiceItems [];

    @JsonProperty("subtotal")
    private BigDecimal subtotal;

    @JsonProperty("vat")
    private BigDecimal vat;

    @JsonProperty("total")
    private BigDecimal total;

//    "vat":31200
//            "subtotal":124800
//            "total":156000
}
