package com.masteraluminio.gerenciadopedidos.repositories;

import com.masteraluminio.gerenciadopedidos.model.Order;
import com.masteraluminio.gerenciadopedidos.model.enums.ProgressStatus;
import org.hibernate.validator.internal.metadata.provider.ProgrammaticMetaDataProvider;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    Page<Order> findAllByProgressStatusIn(List<ProgressStatus> status, Pageable pageable);

    @Query("""
    SELECT COUNT(p) FROM Order p
        WHERE p.progressStatus = :status
    """)
    Long findCountByStatus(@Param("status") ProgressStatus status);
}
