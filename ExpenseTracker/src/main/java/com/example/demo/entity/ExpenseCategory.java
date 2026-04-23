package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
public class ExpenseCategory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Many mappings belong to one expense
     */
    @ManyToOne
    @JoinColumn(name = "expense_id")
    private Expense expense;

    /**
     * Many mappings belong to one category
     */
    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;

    // GETTERS & SETTERS

    public Long getId() {
        return id;
    }

    public Expense getExpense() {
        return expense;
    }

    public Category getCategory() {
        return category;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setExpense(Expense expense) {
        this.expense = expense;
    }

    public void setCategory(Category category) {
        this.category = category;
    }
}