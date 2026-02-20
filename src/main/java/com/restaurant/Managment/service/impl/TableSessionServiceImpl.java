package com.restaurant.Managment.service.impl;

import com.restaurant.Managment.entity.SessionStatus;
import com.restaurant.Managment.entity.Table;
import com.restaurant.Managment.entity.TableSession;
import com.restaurant.Managment.exception.InvalidOperationException;
import com.restaurant.Managment.exception.ResourceNotFoundException;
import com.restaurant.Managment.repository.TableSessionRepository;
import com.restaurant.Managment.service.TableService;
import com.restaurant.Managment.service.TableSessionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor

public class TableSessionServiceImpl implements TableSessionService {
    private final TableSessionRepository tableSessionRepository;
    private final TableService tableService;

    @Override
    public List<TableSession> getAllTableSessions() {
        return tableSessionRepository.findAll();
    }

    @Override
    public List<TableSession> getActiveSessions() {
        return tableSessionRepository.findByStatus(SessionStatus.ACTIVE);
    }

    @Override
    public List<TableSession> getSessionsByTableId(Long tableId) {
        return tableSessionRepository.findByTableId(tableId);
    }

    @Override
    public TableSession openTableSession(Long tableId) {

        Table table = tableService.getTableById(tableId);

       List<TableSession> existingSessions = tableSessionRepository.findByTableIdAndStatus(tableId,SessionStatus.ACTIVE);

        if (!existingSessions.isEmpty()) {
            throw new InvalidOperationException("Тази маса вече има активна сесия");
        }

        TableSession newTableSession = TableSession.builder()
                .table(table)
                .status(SessionStatus.ACTIVE)
                .totalAmount(BigDecimal.ZERO)
                .build();

        return tableSessionRepository.save(newTableSession);
    }

    @Override
    public TableSession closeTableSession(Long tableSessionId) {

        TableSession tableSession = getTableSessionById(tableSessionId);

        if(tableSession.getStatus() == SessionStatus.COMPLETE){
            throw new InvalidOperationException("Тази маса вече е с завършена поръчка");
        }
        tableSession.setStatus(SessionStatus.COMPLETE);
        tableSession.setCompletedAt(LocalDateTime.now());
        return tableSessionRepository.save(tableSession);
    }

    @Override
    public TableSession getTableSessionById(Long id) {
        return tableSessionRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Няма активна сесия за маса с ID: " + id));
    }

    @Override
    public TableSession getActiveSessionByTableId(Long tableId) {
        return tableSessionRepository.findByTableIdAndStatus(tableId,SessionStatus.ACTIVE).stream().findFirst().orElseThrow(() -> new RuntimeException("Няма активна сесия за маса с ID: " + tableId));
    }

    @Override
    public TableSession updateTotalAmount(Long tableSessionId, BigDecimal totalAmount) {
        TableSession tableSession = getTableSessionById(tableSessionId);
        tableSession.setTotalAmount(totalAmount);
        return tableSessionRepository.save(tableSession);
    }
}

