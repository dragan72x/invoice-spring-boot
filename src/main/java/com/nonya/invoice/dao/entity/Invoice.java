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
import lombok.Data;
import org.hibernate.annotations.Generated;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Date;
import java.time.LocalDate;

@Data
@Entity
@Table(name = "invoice")
public class Invoice implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "id", nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

//    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "org")
    private Long org;

    @Column(name = "nbr", nullable = false)
    private Long nbr;

    @Column(name = "issuer")
    private Long issuer;

    @Column(name = "invoice_user")
    private Long invoiceUser;

    @Column(name = "customer")
    private Long customer;

    @Generated
    @Column(name = "created")
    private LocalDate created;

    @Column(name = "due")
    private Date due;

    @Column(name = "executed")
    private Date executed;

    @Column(name = "subtotal")
    private BigDecimal subtotal;

    @Column(name = "vat")
    private BigDecimal vat;

    @Column(name = "total")
    private BigDecimal total;
}
