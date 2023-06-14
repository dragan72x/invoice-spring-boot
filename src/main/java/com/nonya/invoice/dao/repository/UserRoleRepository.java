package com.nonya.invoice.dao.repository;

import com.nonya.invoice.dao.entity.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface UserRoleRepository extends JpaRepository<UserRole, Void>, JpaSpecificationExecutor<UserRole> {

}