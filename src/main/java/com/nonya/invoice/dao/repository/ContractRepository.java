package com.nonya.invoice.dao.repository;

import com.nonya.invoice.dao.entity.Contract;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Collection;
import java.util.List;

public interface ContractRepository extends JpaRepository<Contract, Long>, JpaSpecificationExecutor<Contract> {
//    findTopByOrderByIdDesc()findTopByOrderByIdDesc()
//    findFirstByNameOrderByVersionDesc
//    List<String> findByCustomerAndDefaultField(long customer, boolean defaultField );

    @Query("SELECT c FROM Contract c WHERE c.customer = :customerId AND c.defaultField= true")
//    Collection<Contract> findAllContracts(@Param("customerId") Long customerId);
    Contract findAllContracts(@Param("customerId") Long customerId);
}

//    @Query("SELECT u FROM User u WHERE u.status = :status and u.name = :name")
//    User findUserByUserStatusAndUserName(@Param("status") Integer userStatus,
//                                         @Param("name") String userName);


    