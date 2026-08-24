package com.example.demo1.repository;

import com.example.demo1.model.Enrollment;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class EnrollmentRepository {
    private final List<Enrollment> enrollments = new ArrayList<>(List.of(
            new Enrollment(1001L, "Bùi Công Sơn", 101L),
            new Enrollment(1002L, "Bùi Công Sơn", 102L),
            new Enrollment(1003L, "Phạm Minh Đức", 101L),
            new Enrollment(1004L, "Vũ Hải Đăng", 103L)
    ));

    public List<Enrollment> findAll() {
        return this.enrollments;
    }
}