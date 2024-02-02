package com.nonya.invoice.dao.entity;

import com.nonya.invoice.ReferenceUser;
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

    @Column(name = "created")
    private Date created;

    @Column(name = "valid_from")
    private Date validFrom;

    @Column(name = "completed")
    private Date completed;

    @Column(name = "payment_term")
    private String paymentTerm;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reference_user")
    private ReferenceUser referenceUser;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "org")
    private Organization org;

}

