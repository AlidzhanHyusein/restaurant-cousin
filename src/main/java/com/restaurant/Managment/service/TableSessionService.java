package com.restaurant.Managment.service;

import com.restaurant.Managment.entity.SessionStatus;
import com.restaurant.Managment.entity.TableSession;

import java.math.BigDecimal;
import java.util.List;

public interface TableSessionService {

    List<TableSession> getAllTableSessions();

    List<TableSession> getActiveSessions();

    List<TableSession> getSessionsByTableId(Long tableId);

    TableSession openTableSession(Long tableId);

    TableSession closeTableSession(Long tableSessionId);

    TableSession getTableSessionById(Long id);

    TableSession getActiveSessionByTableId(Long tableId);

    TableSession updateTotalAmount(Long tableSessionId, BigDecimal totalAmount);
}
