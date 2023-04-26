package com.nonya.invoice.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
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
}
