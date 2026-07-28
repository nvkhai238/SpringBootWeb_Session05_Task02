package com.example.student_management.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

// Entity dai dien cho bang courses trong co so du lieu
@Entity
@Table(name = "courses")
public class Course {

    // Khoa chinh tu dong tang
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Ten khoa hoc
    @Column(nullable = false)
    private String title;

    // Mo ta khoa hoc
    @Column(columnDefinition = "TEXT")
    private String description;

    // Ten giang vien
    @Column(nullable = false)
    private String instructor;

    // Gia khoa hoc (don vi: VND)
    private Double price;

    // Thoi gian tao khoa hoc
    @Column(name = "created_at")
    private LocalDateTime createdAt;

    // Constructor mac dinh - bat buoc cho JPA
    public Course() {}

    // Constructor day du
    public Course(Long id, String title, String description, String instructor,
                  Double price, LocalDateTime createdAt) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.instructor = instructor;
        this.price = price;
        this.createdAt = createdAt;
    }

    // Gan thoi gian truoc khi luu vao database lan dau
    @PrePersist
    protected void onCreate() {
        if (createdAt == null) {
            createdAt = LocalDateTime.now();
        }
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
