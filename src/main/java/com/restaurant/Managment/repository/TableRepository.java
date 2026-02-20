package com.restaurant.Managment.repository;

import com.restaurant.Managment.entity.Location;
import com.restaurant.Managment.entity.Table;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TableRepository extends JpaRepository<Table, Long> {

    List<Table> findByLocation(Location location);
    Table findByTableNumber(Integer tableNumber);
}
