package com.example.expensetracker.model;

public class Category {

    private Long id;
    private String name;
    private String description;
    private String color;
    private boolean active;

    public Category() {}

    public Category(Long id, String name, String description, String color, boolean active) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.color = color;
        this.active = active;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}
