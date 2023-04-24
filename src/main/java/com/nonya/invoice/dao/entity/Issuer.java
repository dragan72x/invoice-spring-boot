package com.nonya.invoice.dao.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.sql.Date;

@Data
@Getter
@Setter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "issuer")
public class Issuer implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "id", nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "companyname")
    private String companyname;

    @Column(name = "vatnumber")
    private String vatnumber;

    @Column(name = "name")
    private String name;

    @Column(name = "companyaddress")
    private String companyaddress;

    @Column(name = "companyaddress2")
    private String companyaddress2;

    @Column(name = "companycountry")
    private String companycountry;

    @Column(name = "email")
    private String email;

    @Column(name = "phone")
    private String phone;

    @Column(name = "web")
    private String web;

    @Column(name = "bankgiro")
    private String bankgiro;

    @Column(name = "swish")
    private String swish;

    @Column(name = "clearingnummer")
    private String clearingnummer;

    @Column(name = "kontonummer")
    private String kontonummer;

    @Column(name = "reference")
    private String reference;

    @Column(name = "is_active")
    private Boolean active;

    @Column(name = "created", nullable = false)
    private Date created;

}
