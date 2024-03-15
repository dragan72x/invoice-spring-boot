package com.nonya.invoice.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Setter
@Getter
public class IssuerDto {
    private Long id;
    private Long org;
    private Long invoiceUser;
    private Long customer;
    private String companyname;
    private String vatnumber;
    private String name;
    private String address;
    private String address2;
    private String zip;
    private String city;
    private String state;
    private String country;
    private String email;
    private String phone;
    private String web;
    private String bankgiro;
    private String swish;
    private String clearingnummer;
    private String kontonummer;
    private String reference;
    private Boolean isActive;
    private LocalDate created;
}