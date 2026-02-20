package com.restaurant.Managment.service;

import com.restaurant.Managment.entity.Location;
import com.restaurant.Managment.entity.Table;

import java.util.List;

public interface TableService {

    List<Table> getAllTables();
    List<Table> getTablesByLocation(Location location);
    Table getTableById(Long id);
    Table getTableByNumber(Integer tableNumber);
    Table createTable(Table table);
    Table updateTable(Long id,Table table);
    void deleteTable(Long id);

}
