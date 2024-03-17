package com.nonya.invoice.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.nonya.invoice.dto.InvoiceItemDTO;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.sql.Date;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class InvoiceRequestDto {
    private Long id;

    @JsonProperty("org")
    private long org;

    @JsonProperty("issuerId")
    private long issuerId;

    @JsonProperty("customerId")
    private long customerId;

    @JsonProperty("contractId")
    private long contractId;

    @JsonProperty("invoiceUser")
    private long invoiceUser;

    @JsonProperty("due")
    private Date due;

    @JsonProperty("performed")
    private Date performed;

    @JsonProperty("invoiceItems")
    private InvoiceItemDTO[] invoiceItems;

    @JsonProperty("vat")
    private BigDecimal vat;

    @JsonProperty("subtotal")
    private BigDecimal subtotal;

    @JsonProperty("total")
    private BigDecimal total;
//    "vat":31200
//            "subtotal":124800
//            "total":156000
}
