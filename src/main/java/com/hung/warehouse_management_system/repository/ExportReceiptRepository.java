package com.hung.warehouse_management_system.repository;

import com.hung.warehouse_management_system.entity.Customer;
import com.hung.warehouse_management_system.entity.Employee;
import com.hung.warehouse_management_system.entity.ExportReceipt;
import com.hung.warehouse_management_system.repository.projection.ReceiptPeriodSummaryView;
import com.hung.warehouse_management_system.repository.projection.RecentReceiptView;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface ExportReceiptRepository extends JpaRepository<ExportReceipt, Long> {
    @Override
    @EntityGraph(attributePaths = {"employee", "customer", "details", "details.product"})
    List<ExportReceipt> findAll();

    Optional<ExportReceipt> findByEmployee(Employee employee);

    Optional<ExportReceipt> findByCustomer(Customer customer);

    @Query("""
            select count(r) as receiptCount,
                   sum(r.totalAmount) as totalAmount
            from ExportReceipt r
            where r.createdAt >= :start
              and r.createdAt < :end
            """)
    ReceiptPeriodSummaryView summarizeByCreatedAtBetween(@Param("start") LocalDateTime start,
                                                         @Param("end") LocalDateTime end);

    @Query("""
            select r.exportId as id,
                   c.businessName as partnerName,
                   e.fullName as employeeName,
                   r.totalAmount as totalAmount,
                   r.createdAt as createdAt
            from ExportReceipt r
            left join r.customer c
            left join r.employee e
            order by r.createdAt desc, r.exportId desc
            """)
    List<RecentReceiptView> findRecent(Pageable pageable);
}
