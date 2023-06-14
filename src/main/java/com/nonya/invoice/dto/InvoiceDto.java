package com.nonya.invoice.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Date;
import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class InvoiceDto implements Serializable {
    private Long id;
    private Long nbr;
    private Long issuer;
    private Long invoiceUser;
    private Long customer;
//    private LocalDate created;
    private Date due;
    private Date executed;
    private BigDecimal subtotal;
    private BigDecimal vat;
    private BigDecimal total;

}
