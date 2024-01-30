package com.nonya.invoice.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class UserOrganizationMappingDTO {
    private Long userId;
    private Long organizationId;
    private Long issuerId;
    private Long roleId;
}
