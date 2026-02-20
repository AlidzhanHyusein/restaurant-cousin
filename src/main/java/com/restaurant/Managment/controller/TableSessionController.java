package com.restaurant.Managment.controller;

import com.restaurant.Managment.entity.Table;
import com.restaurant.Managment.entity.TableSession;
import com.restaurant.Managment.service.TableSessionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/table-sessions")
@RequiredArgsConstructor
public class TableSessionController {

    private final TableSessionService tableSessionService;


    @GetMapping
    public ResponseEntity<List<TableSession>> getAllTableSessions(){
        List<TableSession> tableSessions = tableSessionService.getAllTableSessions();
        return ResponseEntity.ok(tableSessions);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TableSession> getTableSessionById(@PathVariable Long id){
        TableSession tableSession = tableSessionService.getTableSessionById(id);
        return ResponseEntity.ok(tableSession);
    }

    @GetMapping("/active")
    public ResponseEntity<List<TableSession>> getActiveTableSessions(){
        List<TableSession> tableSessionList = tableSessionService.getActiveSessions();
        return ResponseEntity.ok(tableSessionList);
    }

    @GetMapping("/table/{tableId}")
    public ResponseEntity<List<TableSession>> getSessionsByTableId(@PathVariable Long tableId){
        List<TableSession> tableSessionList = tableSessionService.getSessionsByTableId(tableId);
        return ResponseEntity.ok(tableSessionList);
    }

    @PostMapping("/open/{tableId}")
    public ResponseEntity<TableSession> openTableSession(@PathVariable Long tableId){
        TableSession tableSession = tableSessionService.openTableSession(tableId);
        return ResponseEntity.ok(tableSession);
    }

    @PutMapping("/{id}/close")
    public ResponseEntity<TableSession> closeTableSession(@PathVariable Long id){
        TableSession tableSession = tableSessionService.closeTableSession(id);
        return ResponseEntity.ok(tableSession);
    }

    @PutMapping("/{id}/total")
    public ResponseEntity<TableSession> updateTotalAmount(@PathVariable Long id,@Valid @RequestBody BigDecimal totalAmount){
        TableSession tableSession = tableSessionService.updateTotalAmount(id,totalAmount);
        return ResponseEntity.ok(tableSession);
    }
}
