package com.example.demo1.repository;

import com.example.demo1.model.Course;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class CourseRepository {
    private final List<Course> courses = new ArrayList<>(List.of(
            new Course(101L, "Lập trình Java Cơ Bản", "ACTIVE", 1L),
            new Course(102L, "Xây dựng RESTful API với Spring Boot", "ACTIVE", 1L),
            new Course(103L, "Cơ sở dữ liệu MySQL & Hibernate", "ACTIVE", 2L),
            new Course(104L, "Thiết kế kiến trúc Microservices", "DRAFT", 3L)
    ));

    public List<Course> findAll() {
        return this.courses;
    }
}