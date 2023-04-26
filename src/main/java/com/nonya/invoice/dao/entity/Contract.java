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

@Entity
@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

@Table(name = "contract")
public class Contract implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "id", nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "rate")
    private Long rate;

    @Column(name = "is_default")
    private Boolean defaultField;

    @Column(name = "customer")
    private Long customer;

    @Column(name = "created", nullable = false)
    private Date created;

    @Column(name = "valid_from", nullable = false)
    private Date validFrom;

    @Column(name = "completed", nullable = false)
    private Date completed;

    @Column(name = "payment_term")
    private String payment_term;
}

