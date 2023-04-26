package com.nonya.invoice.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.sql.Date;
//@Data
//@NoArgsConstructor
//@AllArgsConstructor
@Setter
@Getter
public class CustomerDto {
        private Long id;
        private String name;
        private String address;
        private String address2;
        private String zip;
        private String city;
        private String state;
        private String country;
        private String reference;
        private Boolean defaultField;
        private Date created;
}
