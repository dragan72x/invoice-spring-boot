package com.nonya.invoice.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.Date;

//@NoArgsConstructor
//@AllArgsConstructor
@Setter
@Getter
public class InvoiceRequestDto {
    private Long id;
    private Date created;
    private Date due;
    private Date executed;
    //    private Long id;
//    private Long issuer;
//    private Long customer;
//    private Date created;
//    private Date due;
//    private IssuerDto issuerDto;
    @JsonProperty("customer")
    private CustomerDto customerDto;

    @JsonProperty("issuer")
    private IssuerDto issuerDto;



//    private String clientName;
//    private String clientAddress;
//    private String clientAddress2;
//    private String clientCountry;
//    private String invoiceNumber;
//    private String invoiceDate;
//    private String invoiceDueDate;


}
