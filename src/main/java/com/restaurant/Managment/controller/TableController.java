package com.restaurant.Managment.controller;

import com.restaurant.Managment.entity.Location;
import com.restaurant.Managment.entity.Table;
import com.restaurant.Managment.service.TableService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tables")
@RequiredArgsConstructor
public class TableController {

    private final TableService tableService;

    @GetMapping
    public ResponseEntity<List<Table>> getAllTables(){
        List<Table> tables = tableService.getAllTables();
        return ResponseEntity.ok(tables);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Table> getTableById(@PathVariable Long id){
        Table table = tableService.getTableById(id);
        return ResponseEntity.ok(table);
    }

    @GetMapping("/location/{location}")
    public ResponseEntity<List<Table>> getTablesByLocation(@PathVariable Location location){
        List<Table> tables = tableService.getTablesByLocation(location);
        return ResponseEntity.ok(tables);
    }

    @GetMapping("/number/{tableNumber}")
    public ResponseEntity<Table> getTableByNumber(@PathVariable Integer tableNumber){
        Table table = tableService.getTableByNumber(tableNumber);
        return ResponseEntity.ok(table);
    }

    @PostMapping
    public ResponseEntity<Table> createTable(@Valid @RequestBody Table table){
        Table table1 = tableService.createTable(table);
        return ResponseEntity.status(HttpStatus.CREATED).body(table1);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Table> updateTable(@PathVariable Long id, @Valid @RequestBody Table table){
        Table tableUpdated = tableService.updateTable(id, table);
        return ResponseEntity.ok(tableUpdated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTable(@PathVariable Long id){
        tableService.deleteTable(id);
        return ResponseEntity.noContent().build();
    }
}
