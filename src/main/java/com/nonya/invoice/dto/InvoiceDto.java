package com.nonya.invoice.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Date;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class InvoiceDto implements Serializable {
    private Long id;
    private Long issuer;
    private Long customer;
    private Date created;
    private Date due;
    private Date executed;
    private BigDecimal subtotal;
    private BigDecimal vat;
    private BigDecimal total;
}
