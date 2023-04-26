package com.nonya.invoice.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Date;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class ContractDto {
    private Long id;
    private Long rate;
    private Boolean defaultField;
    private Long customer;
    private Date created;
    private Date validFrom;
    private Date completed;
    private String payment_term;
}
