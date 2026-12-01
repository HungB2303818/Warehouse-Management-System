package com.hung.warehouse_management_system.repository;

import com.hung.warehouse_management_system.entity.ExportDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ExportDetailRepository extends JpaRepository<ExportDetail, Long> {

}
