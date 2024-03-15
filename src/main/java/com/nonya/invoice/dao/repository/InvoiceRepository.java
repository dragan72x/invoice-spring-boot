package com.nonya.invoice.dao.repository;

import com.nonya.invoice.dao.entity.Invoice;
import com.nonya.invoice.dao.entity.Organization;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface InvoiceRepository extends JpaRepository<Invoice, Long>, JpaSpecificationExecutor<Invoice> {
    //    Invoice findFirst();
    Invoice findTopByOrderByIdDesc();

    @Query("SELECT i FROM Invoice i WHERE i.org = :orgId ORDER BY i.id DESC")
    Invoice findTopByOrgOrderByIdDesc(@Param("orgId") Long orgId);


    @Query("SELECT i FROM Invoice i WHERE i.org = :orgNumber AND i.nbr = (SELECT MAX(in.nbr) FROM Invoice in WHERE in.org = :orgNumber)")
    Invoice findTopByOrgOrderByNbrDesc(Long orgNumber);
}