package com.hung.warehouse_management_system.repository;

import com.hung.warehouse_management_system.entity.Employee;
import com.hung.warehouse_management_system.entity.ImportReceipt;
import com.hung.warehouse_management_system.repository.projection.ReceiptPeriodSummaryView;
import com.hung.warehouse_management_system.repository.projection.RecentReceiptView;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.awt.print.Pageable;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface ImportReceiptRepository extends JpaRepository<ImportReceipt, Long> {

    Optional<ImportReceipt> findByEmployeeAndImportId(Employee employee, Long importId);

    List<ImportReceipt> findByEmployee(Employee employee);

    @Query("""
            select count(r) as receiptCount,
                   sum(r.totalAmount) as totalAmount
            from ImportReceipt r
            where r.createdAt >= :start
              and r.createdAt < :end
            """)
    ReceiptPeriodSummaryView summarizeByCreatedAtBetween(@Param("start") LocalDateTime start,
                                                         @Param("end") LocalDateTime end);

    @Query("""
            select r.importId as id,
                   s.supplierName as partnerName,
                   e.fullName as employeeName,
                   r.totalAmount as totalAmount,
                   r.createdAt as createdAt
            from ImportReceipt r
            left join r.supplier s
            left join r.employee e
            order by r.createdAt desc, r.importId desc
            """)
    List<RecentReceiptView> findRecent(Pageable pageable);
}
