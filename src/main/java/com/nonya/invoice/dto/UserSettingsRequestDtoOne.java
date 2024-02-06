package com.nonya.invoice.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.nonya.invoice.dao.entity.InvoiceUser;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class UserSettingsRequestDtoOne {
    private Long id;
    private InvoiceUser invoiceUser;
    private String key;
    private String value;
}
