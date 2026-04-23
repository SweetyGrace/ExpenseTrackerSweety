package com.example.demo.service;


import java.util.*;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.*;
import org.springframework.stereotype.Service;

import com.example.demo.dto.*;

import com.example.demo.entity.*;

import com.example.demo.repository.*;

import org.springframework.transaction.annotation.Transactional;

@Service
public class ExpenseService {

    // Logger for tracking operations
    private static final Logger logger = LoggerFactory.getLogger(ExpenseService.class);

    // Repositories & dependent services
    @Autowired private ExpenseRepository expenseRepo;
    @Autowired private UserService userService;
    @Autowired private CategoryService categoryService;
    @Autowired private ExpenseCategoryRepository expenseCategoryRepo;
    

    /**
     * Create a new expense with category mappings
     */
    public ExpenseDTO createExpense(CreateExpenseRequestDTO request) {

        logger.info("Creating expense for user: {}", request.getUserId());

        // Fetch required entities
        User user = userService.getUserEntity(request.getUserId());
        List<Category> categories = categoryService.getByIds(request.getCategoryIds());

        // Build Expense entity
        Expense expense = new Expense();
        expense.setAmount(request.getAmount());
        expense.setDescription(request.getDescription());
        expense.setDate(request.getDate());
        expense.setUser(user);

        // Create mapping table entries (Expense <-> Category)
        List<ExpenseCategory> mappings = categories.stream().map(cat -> {
            ExpenseCategory ec = new ExpenseCategory();
            ec.setExpense(expense);
            ec.setCategory(cat);
            return ec;
        }).toList();

        expense.setExpenseCategories(mappings);

        // Save expense (cascades mappings if configured)
        Expense saved = expenseRepo.save(expense);

        return mapToDTO(saved);
    }

    /**
     * Fetch all expenses
     */
    public List<ExpenseDTO> getAll() {
        return expenseRepo.findAll()
                .stream()
                .map(this::mapToDTO)
                .toList();
    }
    
    /**
     * Fetch single expense by ID
     */
    public ExpenseDTO getById(Long id) {

        Expense expense = expenseRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Expense not found"));

        return mapToDTO(expense);
    }

    /**
     * Delete expense by ID
     */
    public void delete(Long id) {

        logger.info("Deleting expense: {}", id);

        Expense expense = expenseRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Expense not found"));

        expenseRepo.delete(expense);
    }

    /**
     * Update expense details and replace category mappings
     */
    @Transactional
    public ExpenseDTO update(Long id, CreateExpenseRequestDTO request) {

        Expense expense = expenseRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Expense not found"));

        // Update basic fields
        expense.setAmount(request.getAmount());
        expense.setDescription(request.getDescription());
        expense.setDate(request.getDate());

        // Remove old category mappings (important to avoid duplicates)
        expenseCategoryRepo.deleteByExpenseId(id);

        // Add new mappings
        List<Category> categories = categoryService.getByIds(request.getCategoryIds());

        List<ExpenseCategory> mappings = new ArrayList<>();

        for (Category cat : categories) {
            ExpenseCategory ec = new ExpenseCategory();
            ec.setExpense(expense);
            ec.setCategory(cat);
            mappings.add(ec);
        }

        expense.setExpenseCategories(mappings);

        Expense saved = expenseRepo.save(expense);

        return mapToDTO(saved);
    }
    

    /**
     * Remove a specific category from an expense
     */
    public void removeCategory(Long expenseId, Long categoryId) {

        logger.info("Removing category {} from expense {}", categoryId, expenseId);

        // Ensure expense exists
        expenseRepo.findById(expenseId)
                .orElseThrow(() -> new RuntimeException("Expense not found"));

        // Delete mapping directly
        expenseCategoryRepo.deleteByExpenseIdAndCategoryId(expenseId, categoryId);
    }
    
    /**
     * Add a category to an existing expense
     */
    public void addCategory(Long expenseId, Long categoryId) {

        Expense expense = expenseRepo.findById(expenseId)
                .orElseThrow(() -> new RuntimeException("Expense not found"));

        Category category = categoryService.getByIds(List.of(categoryId)).get(0);

        // Create new mapping
        ExpenseCategory ec = new ExpenseCategory();
        ec.setExpense(expense);
        ec.setCategory(category);

        expenseCategoryRepo.save(ec);
    }

    /**
     * Convert Expense entity -> ExpenseDTO
     */
    private ExpenseDTO mapToDTO(Expense expense) {

        ExpenseDTO dto = new ExpenseDTO();

        dto.setId(expense.getId());
        dto.setAmount(expense.getAmount());
        dto.setDescription(expense.getDescription());
        dto.setDate(expense.getDate());
        dto.setUserId(expense.getUser().getId());

        List<CategoryDTO> categories = new ArrayList<>();

        // Map categories safely (null checks)
        if (expense.getExpenseCategories() != null) {
            categories = expense.getExpenseCategories().stream().map(ec -> {
                CategoryDTO cd = new CategoryDTO();

                if (ec.getCategory() != null) {
                    cd.setId(ec.getCategory().getId());
                    cd.setName(ec.getCategory().getName());
                }

                return cd;
            }).collect(Collectors.toList());
        }

        dto.setCategories(categories);

        return dto;
    }
}