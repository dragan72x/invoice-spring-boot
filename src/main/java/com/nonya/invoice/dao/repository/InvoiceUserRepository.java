package com.nonya.invoice.dao.repository;

import com.nonya.invoice.dao.entity.InvoiceUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface InvoiceUserRepository extends JpaRepository<InvoiceUser, Long>, JpaSpecificationExecutor<InvoiceUser> {

}