package com.restaurant.Managment.service.impl;

import com.restaurant.Managment.entity.Category;
import com.restaurant.Managment.entity.MenuItem;
import com.restaurant.Managment.exception.InvalidOperationException;
import com.restaurant.Managment.exception.ResourceNotFoundException;
import com.restaurant.Managment.repository.MenuItemRepository;
import com.restaurant.Managment.service.MenuItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MenuItemServiceImpl implements MenuItemService {

    private final MenuItemRepository menuItemRepository;
    @Override
    public MenuItem getMenuItemById(Long id) {
        return menuItemRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Такъв продукт не съществива"));
    }

    @Override
    public MenuItem getMenuItemByName(String name) {
        return menuItemRepository.getMenuItemByName(name).orElseThrow(() -> new ResourceNotFoundException("Такъв продукт с това име " + name + " не съществува"));
    }

    @Override
    public List<MenuItem> getAllMenuItems() {
        return menuItemRepository.findAll();
    }

    @Override
    public List<MenuItem> getMenuItemsByCategory(Category category) {
        return menuItemRepository.findByCategory(category);
    }

    @Override
    public MenuItem createMenuItem(MenuItem menuItem) {
        return menuItemRepository.save(menuItem);
    }

    @Override
    public MenuItem updateMenuItem(Long id, MenuItem menuItem) {

        MenuItem menuItemToUpdate = getMenuItemById(id);
        menuItemToUpdate.setName(menuItem.getName());
        menuItemToUpdate.setPrice(menuItem.getPrice());
        menuItemToUpdate.setCategory(menuItem.getCategory());

        return menuItemRepository.save(menuItemToUpdate);
    }

    @Override
    public void deleteMenuItem(Long id) {
        MenuItem menuItemToDelete = getMenuItemById(id);
        menuItemRepository.delete(menuItemToDelete);
    }
}
