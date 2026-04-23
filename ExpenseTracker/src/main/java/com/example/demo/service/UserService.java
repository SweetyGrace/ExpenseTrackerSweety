package com.example.demo.service;

import java.util.*;
import java.util.stream.Collectors;

import org.slf4j.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.*;
import com.example.demo.entity.*;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.UserRepository;

@Service
public class UserService {

    // Logger for tracking service-level operations
    private static final Logger logger = LoggerFactory.getLogger(UserService.class);

    // Repository to interact with User table
    @Autowired
    private UserRepository userRepo;

    /**
     * Creates a new user from DTO and saves to DB
     */
    public UserDTO createUser(UserDTO dto) {
        logger.info("Creating user: {}", dto.getEmail());

        // Convert DTO -> Entity
        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());

        // Save to database
        User saved = userRepo.save(user);

        // Convert Entity -> DTO (response)
        UserDTO res = new UserDTO();
        res.setId(saved.getId());
        res.setName(saved.getName());
        res.setEmail(saved.getEmail());

        return res;
    }

    /**
     * Fetch all users and convert to DTO list
     */
    public List<UserDTO> getAllUsers() {
        return userRepo.findAll().stream().map(user -> {
            UserDTO dto = new UserDTO();
            dto.setId(user.getId());
            dto.setName(user.getName());
            dto.setEmail(user.getEmail());
            return dto;
        }).collect(Collectors.toList());
    }

    /**
     * Fetch user entity by ID or throw exception if not found
     */
    public User getUserEntity(Long id) {
        return userRepo.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }

    /**
     * Fetch single user and return as DTO
     */
    public UserDTO getUserById(Long id) {
        User user = getUserEntity(id);

        UserDTO dto = new UserDTO();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());

        return dto;
    }

    /**
     * Get all expenses of a user along with their categories
     */
    public List<ExpenseDTO> getUserExpenses(Long userId) {

        // Ensure user exists
        User user = getUserEntity(userId);

        // Return empty list if no expenses
        if (user.getExpenses() == null) return new ArrayList<>();

        return user.getExpenses().stream().map(exp -> {

            // Map Expense -> ExpenseDTO
            ExpenseDTO dto = new ExpenseDTO();
            dto.setId(exp.getId());
            dto.setAmount(exp.getAmount());
            dto.setDescription(exp.getDescription());
            dto.setDate(exp.getDate());
            dto.setUserId(userId);

            List<CategoryDTO> categories = new ArrayList<>();

            // Map categories if present
            if (exp.getExpenseCategories() != null) {
                categories = exp.getExpenseCategories().stream().map(ec -> {
                    CategoryDTO c = new CategoryDTO();
                    c.setId(ec.getCategory().getId());
                    c.setName(ec.getCategory().getName());
                    return c;
                }).toList();
            }

            dto.setCategories(categories);

            return dto;

        }).toList();
    }

    /**
     * Delete user by ID
     */
    public void deleteUser(Long id) {
        userRepo.delete(getUserEntity(id)); // Ensures user exists before delete
    }
}