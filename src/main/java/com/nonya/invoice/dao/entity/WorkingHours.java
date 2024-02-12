package com.nonya.invoice.dao.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.io.Serializable;

@Data
@Entity
@Table(name = "working_hours")
public class WorkingHours implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "year")
    private Long year;

    @Column(name = "month")
    private String month;

    @Column(name = "working_days")
    private Long workingDays;

    @Column(name = "working_hours")
    private Long workingHours;
}
