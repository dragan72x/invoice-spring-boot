package com.nonya.invoice.dao.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Date;

@Data
@Entity
@Table(name = "invoice")
public class Invoice implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "id", nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "issuer")
    private Long issuer;

    @Column(name = "customer")
    private Long customer;

    @Column(name = "created", nullable = false)
    private Date created;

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
