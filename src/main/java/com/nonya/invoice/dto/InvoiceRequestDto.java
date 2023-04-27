package com.nonya.invoice.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

import java.sql.Date;

//import java.util.Date;

//@NoArgsConstructor
//@AllArgsConstructor
@Setter
@Getter
public class InvoiceRequestDto {
    private Long id;

    @JsonProperty("invoiceDate")
    private Date created;

    @JsonProperty("invoiceDueDate")
    private Date due;

    @JsonProperty("executedDate")
    private Date executed;

    @JsonProperty("customer")
    private CustomerDto customerDto;

    @JsonProperty("issuer")
    private IssuerDto issuerDto;

    @JsonProperty("InvoiceItems")
    private InvoiceItemDTO invoiceItems [];
}
