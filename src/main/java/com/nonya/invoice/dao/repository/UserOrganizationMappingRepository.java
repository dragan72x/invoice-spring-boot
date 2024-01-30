package com.nonya.invoice.dao.repository;

import com.nonya.invoice.dao.entity.UserOrganizationMapping;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface UserOrganizationMappingRepository extends JpaRepository<UserOrganizationMapping, Long>, JpaSpecificationExecutor<UserOrganizationMapping> {

}