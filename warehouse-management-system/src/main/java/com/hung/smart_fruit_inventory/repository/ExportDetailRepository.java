package com.hung.smart_fruit_inventory.repository;

import com.hung.smart_fruit_inventory.entity.ExportDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ExportDetailRepository extends JpaRepository<ExportDetail, Long> {

}
