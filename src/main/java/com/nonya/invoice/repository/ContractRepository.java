package com.nonya.invoice.repository;

import com.nonya.invoice.entity.Contract;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface ContractRepository extends JpaRepository<Contract, Long>, JpaSpecificationExecutor<Contract> {
//    findTopByOrderByIdDesc()findTopByOrderByIdDesc()
//    findFirstByNameOrderByVersionDesc
}