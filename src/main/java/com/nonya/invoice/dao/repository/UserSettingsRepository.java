package com.nonya.invoice.dao.repository;

import com.nonya.invoice.dao.entity.UserSettings;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface UserSettingsRepository extends JpaRepository<UserSettings, Long>, JpaSpecificationExecutor<UserSettings> {
    //    @Query("SELECT us FROM UserSettings us " +
//            "JOIN us.invoiceUser iu " +
//            "JOIN us.org o " +
//            "WHERE iu.name = :invoiceUserName AND o.name = :orgName")
//    List<UserSettings> findByInvoiceUserNameAndOrgName(@Param("invoiceUserName") String invoiceUserName, @Param("orgName") String orgName);
    @Query("SELECT us FROM UserSettings us " +
            "JOIN us.invoiceUser iu " +
            "JOIN us.org o " +
            "WHERE iu.id = :invoiceUserId AND o.id = :orgId")
    List<UserSettings> findByInvoiceUserIdAndOrgId(@Param("invoiceUserId") Long invoiceUserId, @Param("orgId") Long orgId);

    @Query("SELECT us FROM UserSettings us " +
            "JOIN us.invoiceUser iu " +
            "JOIN us.org o " +
            "WHERE iu.id = :invoiceUserId AND o.id = :orgId AND us.key = :key")
    Optional<UserSettings> findByInvoiceUserIdAndOrgIdAndKey(@Param("invoiceUserId") Long invoiceUserId,
                                                             @Param("orgId") Long orgId,
                                                             @Param("key") String key);
}