package com.nonya.invoice.dao.repository;

import com.nonya.invoice.dao.entity.InvoiceUser;
import com.nonya.invoice.dao.entity.Organization;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

//public interface InvoiceUserRepository extends JpaRepository<InvoiceUser, Long>, JpaSpecificationExecutor<InvoiceUser> {
//    Optional<InvoiceUser> findByNameAndOrgIdIgnoreCase(String name, Long orgId);
//}

//public interface InvoiceUserRepository extends JpaRepository<InvoiceUser, Long> {
//    Optional<InvoiceUser> findByNameAndOrgId(String name, Long orgId);
//}


public interface InvoiceUserRepository extends JpaRepository<InvoiceUser, Long> {
    @Query("SELECT i FROM InvoiceUser i WHERE LOWER(i.name) = LOWER(:name) AND i.org.id = :orgId")
    Optional<InvoiceUser> findByNameIgnoreCaseAndOrgId(String name, Long orgId);
}
