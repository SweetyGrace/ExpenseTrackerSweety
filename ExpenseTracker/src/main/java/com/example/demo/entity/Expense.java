package com.example.demo.entity;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.*;


@Entity
public class Expense {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double amount;
    private String description;
    private LocalDate date;

    /**
     * Many expenses belong to one user
     */
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    /**
     * One expense can have multiple category mappings
     */
    @OneToMany(mappedBy = "expense", cascade = CascadeType.ALL)
    private List<ExpenseCategory> expenseCategories;

    // GETTERS & SETTERS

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

    public User getUser() {
        return user;
    }

    public List<ExpenseCategory> getExpenseCategories() {
        return expenseCategories;
    }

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

    public void setUser(User user) {
        this.user = user;
    }

    public void setExpenseCategories(List<ExpenseCategory> expenseCategories) {
        this.expenseCategories = expenseCategories;
    }
}