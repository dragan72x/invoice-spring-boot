package com.nonya.invoice.dao.repository;

import com.nonya.invoice.dao.entity.Organization;
import jakarta.persistence.NonUniqueResultException;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;
import java.util.Optional;

public interface OrganizationRepository extends JpaRepository<Organization, Long>, JpaSpecificationExecutor<Organization> {
    Optional<Organization> findByName(String name);
//    Optional<Organization> findByName(String name) throws NonUniqueResultException;

    // Using @Query with JPQL to define the custom query method
//    @Query("SELECT u FROM Organization u WHERE u.name = ?1")
//    Optional<Organization> getByName(String name);
}