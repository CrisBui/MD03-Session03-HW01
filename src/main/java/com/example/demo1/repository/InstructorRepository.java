package com.example.demo1.repository;

import com.example.demo1.model.Instructor;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class InstructorRepository {
    private final List<Instructor> instructors = new ArrayList<>(List.of(
            new Instructor(1L, "Nguyễn Văn Tuấn", "tuan.nguyen@course.edu.vn"),
            new Instructor(2L, "Trần Thị Mai", "mai.tran@course.edu.vn"),
            new Instructor(3L, "Lê Hoàng Nam", "nam.le@course.edu.vn")
    ));

    public List<Instructor> findAll() {
        return this.instructors;
    }
}