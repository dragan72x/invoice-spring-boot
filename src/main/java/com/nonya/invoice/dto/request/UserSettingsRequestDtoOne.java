package com.nonya.invoice.dto.request;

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
    private Long invoiceUser;
    private String key;
    private String value;
}
