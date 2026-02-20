package com.restaurant.Managment.service.impl;

import com.restaurant.Managment.entity.Location;
import com.restaurant.Managment.entity.Table;
import com.restaurant.Managment.exception.BusinessRuleException;
import com.restaurant.Managment.exception.InvalidOperationException;
import com.restaurant.Managment.exception.ResourceNotFoundException;
import com.restaurant.Managment.repository.TableRepository;
import com.restaurant.Managment.service.TableService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TableServiceImpl implements TableService {
    private final TableRepository tableRepository;

    @Override
    public List<Table> getAllTables() {
        return tableRepository.findAll();
    }

    @Override
    public List<Table> getTablesByLocation(Location location) {
        List<Table> tables = tableRepository.findByLocation(location);

        if(tables.isEmpty()){
            throw new InvalidOperationException("Няма маси " + location);
        }

        return tableRepository.findByLocation(location);
    }

    @Override
    public Table getTableById(Long id) {
        return tableRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Маса не е намерена с ID: " + id));
    }

    @Override
    public Table getTableByNumber(Integer tableNumber) {
        if(tableNumber == null){
            throw new BusinessRuleException("Трябва да въведете номер на маса");
        }
        return tableRepository.findByTableNumber(tableNumber);
    }

    @Override
    public Table createTable(Table table) {
        return tableRepository.save(table);
    }

    @Override
    public Table updateTable(Long id, Table table) {

        Table tableToUpdate = getTableById(id);

        tableToUpdate.setTableNumber(table.getTableNumber());
        tableToUpdate.setLocation(table.getLocation());

        return tableRepository.save(tableToUpdate);
    }

    @Override
    public void deleteTable(Long id) {
        if(id == null){
            throw new BusinessRuleException("Трябва да въведете номер на маса");
        }
        Table tableToDelete = getTableById(id);
        tableRepository.delete(tableToDelete);
    }
}
