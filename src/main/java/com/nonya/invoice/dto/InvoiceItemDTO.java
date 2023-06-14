package com.nonya.invoice.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Setter
@Getter
public class InvoiceItemDTO {
    private String description;
    private Long quantity;
    private BigDecimal rate;
}
