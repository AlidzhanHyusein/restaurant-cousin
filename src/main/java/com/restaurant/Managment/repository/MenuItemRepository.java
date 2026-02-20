package com.restaurant.Managment.repository;

import com.restaurant.Managment.entity.Category;
import com.restaurant.Managment.entity.MenuItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MenuItemRepository extends JpaRepository<MenuItem, Long> {
    List<MenuItem> findByCategory(Category category);

    Optional<MenuItem> getMenuItemByName(String name);
}
