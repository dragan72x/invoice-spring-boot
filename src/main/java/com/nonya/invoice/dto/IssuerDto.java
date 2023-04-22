package com.nonya.invoice.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
//@Builder
public class IssuerDto {
    private Long id;
    private String companyname;
    private String vatnumber;
    private String name;
    private String companyaddress;
    private String companyaddress2;
    private String companycountry;
//    @CheckEmail
    private String email;
//    @CheckMobile
    private String phone;
    private String web;
    private String bankgiro;
    private String swish;
    private String clearingnummer;
    private String kontonummer;
    private String reference;
    private Boolean active;
//    @CheckDate
    private Date created;

}