package com.nonya.invoice.dao.repository;

import com.nonya.invoice.dao.entity.Issuer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface IssuerRepository extends JpaRepository<Issuer, Long>, JpaSpecificationExecutor<Issuer> {

}