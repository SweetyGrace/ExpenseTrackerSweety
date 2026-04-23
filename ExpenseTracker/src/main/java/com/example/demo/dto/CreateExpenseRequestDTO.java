package com.example.demo.dto;

import java.time.LocalDate;
import java.util.List;

/**
 * DTO for creating/updating expense
 */
public class CreateExpenseRequestDTO {

    private Double amount;
    private String description;
    private LocalDate date;

    private Long userId;
    private List<Long> categoryIds;

    //  GETTERS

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

    public List<Long> getCategoryIds() {
        return categoryIds;
    }

    // SETTERS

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

    public void setCategoryIds(List<Long> categoryIds) {
        this.categoryIds = categoryIds;
    }
}