package com.nonya.invoice.dto;

import lombok.Getter;
import lombok.Setter;
@Setter
@Getter
public class InvoiceItemDTO {
    private String description;
    private String quantity;
    private String rate;
}
