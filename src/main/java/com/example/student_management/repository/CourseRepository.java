package com.example.student_management.repository;

import com.example.student_management.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// Repository truy cap du lieu Course tu co so du lieu
// JpaRepository cung cap san phuong thuc findAll(Pageable pageable)
@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    // Khong can them phuong thuc - findAll(Pageable) da co san trong JpaRepository
}
