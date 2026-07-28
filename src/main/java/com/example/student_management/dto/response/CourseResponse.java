package com.example.student_management.dto.response;

import java.time.LocalDateTime;

// DTO tra ve thong tin khoa hoc, tranh circular reference va lo du lieu nhay cam
public class CourseResponse {

    private Long id;
    private String title;
    private String description;
    private String instructor;
    private Double price;
    private LocalDateTime createdAt;

    // Constructor mac dinh
    public CourseResponse() {}

    // Constructor day du
    public CourseResponse(Long id, String title, String description,
                          String instructor, Double price, LocalDateTime createdAt) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.instructor = instructor;
        this.price = price;
        this.createdAt = createdAt;
    }

    // Getters
    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getInstructor() { return instructor; }
    public Double getPrice() { return price; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setInstructor(String instructor) { this.instructor = instructor; }
    public void setPrice(Double price) { this.price = price; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
