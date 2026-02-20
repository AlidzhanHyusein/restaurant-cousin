package com.restaurant.Managment.repository;

import com.restaurant.Managment.entity.SessionStatus;
import com.restaurant.Managment.entity.TableSession;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TableSessionRepository extends JpaRepository<TableSession, Long> {
    List<TableSession> findByTableId(Long tableId);
    List<TableSession> findByStatus(SessionStatus status);
    TableSession getTableSessionById(Long id);

    List<TableSession> findByTableIdAndStatus(Long tableId, SessionStatus status);
}
