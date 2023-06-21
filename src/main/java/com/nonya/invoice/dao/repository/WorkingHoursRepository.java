package com.nonya.invoice.dao.repository;

import com.nonya.invoice.dao.entity.Contract;
import com.nonya.invoice.dao.entity.WorkingHours;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Collection;
import java.util.Optional;

public interface WorkingHoursRepository extends JpaRepository<WorkingHours, Long>, JpaSpecificationExecutor<WorkingHours> {

    Optional<WorkingHours> findByMonth(String month);
//    @Query("SELECT m FROM WorkingHours m WHERE m.month = 'January'")
//    Optional<WorkingHours> findByMonth(@Param("param") String param);

//    @Query("SELECT m FROM WorkingHours m WHERE m.month = :sdfId")
//    Collection<WorkingHours> findByXyz(@Param("sdfId") String sdfId);
}


//    @Query("SELECT c FROM Contract c WHERE c.customer = :customerId AND c.defaultField= true")
////    Collection<Contract> findAllContracts(@Param("customerId") Long customerId);
//    Contract findAllContracts(@Param("customerId") Long customerId);