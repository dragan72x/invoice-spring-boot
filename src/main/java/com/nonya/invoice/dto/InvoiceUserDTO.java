package com.nonya.invoice.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class InvoiceUserDTO {
    private Long id;
    private String name;
    private String email;
    //    private Long org;
    private OrganizationDTO org;
    private Boolean enabled;
}
