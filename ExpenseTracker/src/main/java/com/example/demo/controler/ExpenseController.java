package com.example.demo.controler;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.*;
import com.example.demo.service.*;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {

    @Autowired
    private ExpenseService expenseService;

    //  Create Expense
    @PostMapping
    public ResponseEntity<ExpenseDTO> create(
            @RequestBody CreateExpenseRequestDTO request) {

        return ResponseEntity.ok(expenseService.createExpense(request));
    }

    //  Get All Expenses
    @GetMapping
    public ResponseEntity<List<ExpenseDTO>> getAll() {
        return ResponseEntity.ok(expenseService.getAll());
    }

    //  Get Expense by ID
    @GetMapping("/{id}")
    public ResponseEntity<ExpenseDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(expenseService.getById(id));
    }

    //  Delete Expense
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        expenseService.delete(id);
        return ResponseEntity.ok("Expense deleted");
    }

    //  Update Expense
    @PutMapping("/{id}")
    public ResponseEntity<ExpenseDTO> update(
            @PathVariable Long id,
            @RequestBody CreateExpenseRequestDTO request) {

        return ResponseEntity.ok(expenseService.update(id, request));
    }

    //  Add Category to Expense
    @PostMapping("/{expenseId}/categories/{categoryId}")
    public ResponseEntity<String> addCategory(
            @PathVariable Long expenseId,
            @PathVariable Long categoryId) {

        expenseService.addCategory(expenseId, categoryId);
        return ResponseEntity.ok("Category added");
    }

    //  Remove Category
    @DeleteMapping("/{expenseId}/categories/{categoryId}")
    public ResponseEntity<String> removeCategory(
            @PathVariable Long expenseId,
            @PathVariable Long categoryId) {

        expenseService.removeCategory(expenseId, categoryId);
        return ResponseEntity.ok("Category removed");
    }
}