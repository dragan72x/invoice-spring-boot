package com.nonya.invoice.dao.repository;

import com.nonya.invoice.dao.entity.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface InvoiceRepository extends JpaRepository<Invoice, Long>, JpaSpecificationExecutor<Invoice> {
    //    Invoice findFirst();
    Invoice findTopByOrderByIdDesc();
}