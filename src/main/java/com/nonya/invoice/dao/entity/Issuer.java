package com.nonya.invoice.dao.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDate;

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

//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "org")
//    private Organization org;

    @Column(name = "org")
    private Long org;

    @Column(name = "invoice_user")
    private Long invoiceUser;

    @Column(name = "customer")
    private Long customer;

    @Column(name = "companyname")
    private String companyname;

    @Column(name = "vatnumber")
    private String vatnumber;

    @Column(name = "name")
    private String name;

    @Column(name = "address")
    private String address;

    @Column(name = "address2")
    private String address2;

    @Column(name = "zip")
    private String zip;

    @Column(name = "city")
    private String city;

    @Column(name = "state")
    private String state;

    @Column(name = "country")
    private String country;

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
    private Boolean isActive;

    @Column(name = "created")
    private LocalDate created;




}
