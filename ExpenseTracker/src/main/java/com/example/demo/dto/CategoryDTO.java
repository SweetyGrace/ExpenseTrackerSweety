package com.example.demo.dto;

/**
 * DTO for Category
 */
public class CategoryDTO {

    private Long id;
    private String name;

    // GETTERS

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    // SETTERS

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }
}