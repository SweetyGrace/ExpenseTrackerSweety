package com.example.demo.service;

import java.util.*;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.*;
import org.springframework.stereotype.Service;

import com.example.demo.dto.CategoryDTO;
import com.example.demo.entity.Category;
import com.example.demo.repository.CategoryRepository;

@Service
public class CategoryService {

    // Logger for tracking operations
    private static final Logger logger = LoggerFactory.getLogger(CategoryService.class);

    // Repository to interact with Category table
    @Autowired
    private CategoryRepository categoryRepo;

    /**
     * Create a new category
     */
    public CategoryDTO create(CategoryDTO dto) {

        logger.info("Creating category: {}", dto.getName());

        // Convert DTO -> Entity
        Category category = new Category();
        category.setName(dto.getName());

        // Save to database
        Category saved = categoryRepo.save(category);

        // Update DTO with generated ID
        dto.setId(saved.getId());
        return dto;
    }

    /**
     * Fetch all categories and convert to DTO list
     */
    public List<CategoryDTO> getAll() {
    	
        logger.info("Fetching all categories");

        return categoryRepo.findAll().stream().map(c -> {
            CategoryDTO dto = new CategoryDTO();
            dto.setId(c.getId());
            dto.setName(c.getName());
            return dto;
        }).toList();
    }

    /**
     * Fetch multiple categories by IDs (used internally)
     */
    public List<Category> getByIds(List<Long> ids) {
        return categoryRepo.findAllById(ids);
    }
    
    /**
     * Delete category by ID
     */
    public void delete(Long id) {

        logger.info("Deleting category: {}", id);

        // Ensuring category exists before deleting
        Category category = categoryRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        categoryRepo.delete(category);
    }
}