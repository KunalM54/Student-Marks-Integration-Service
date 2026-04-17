package com.example.studentmarksintegrationservice.marksheet.repository;

import com.example.studentmarksintegrationservice.marksheet.entity.Marksheet;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MarksheetRepository extends JpaRepository<Marksheet, Long> {
}
