package com.example.demo.dto;

import java.time.LocalDate;
import java.util.List;

/**
 * DTO for Expense response
 */
public class ExpenseDTO {

    private Long id;
    private Double amount;
    private String description;
    private LocalDate date;

    private Long userId;
    private List<CategoryDTO> categories;

    // GETTERS

    public Long getId() {
        return id;
    }

    public Double getAmount() {
        return amount;
    }

    public String getDescription() {
        return description;
    }

    public LocalDate getDate() {
        return date;
    }

    public Long getUserId() {
        return userId;
    }

    public List<CategoryDTO> getCategories() {
        return categories;
    }

    // SETTERS

    public void setId(Long id) {
        this.id = id;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public void setCategories(List<CategoryDTO> categories) {
        this.categories = categories;
    }
}