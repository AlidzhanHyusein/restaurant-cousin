package com.restaurant.Managment.service;

import com.restaurant.Managment.entity.Category;
import com.restaurant.Managment.entity.MenuItem;

import java.util.List;

public interface MenuItemService {

    MenuItem getMenuItemById(Long id);
    MenuItem getMenuItemByName(String name);
    List<MenuItem> getAllMenuItems();
    List<MenuItem> getMenuItemsByCategory(Category category);
    MenuItem createMenuItem(MenuItem menuItem);
    MenuItem updateMenuItem(Long id,MenuItem menuItem);
    void deleteMenuItem(Long id);

}
