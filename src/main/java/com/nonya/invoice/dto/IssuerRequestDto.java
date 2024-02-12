package com.nonya.invoice.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class IssuerRequestDto implements Serializable {
    //    private Long id;
//    private Long issuer;
//    private Long customer;
//    private Date created;
//    private Date due;
    private String clientName;
    private String clientAddress;
    private String clientAddress2;
    private String clientCountry;
    private String invoiceNumber;
    private String invoiceDate;
    private String invoiceDueDate;
}
