package com.example.studentmarksintegrationservice.repository;


import com.example.studentmarksintegrationservice.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
