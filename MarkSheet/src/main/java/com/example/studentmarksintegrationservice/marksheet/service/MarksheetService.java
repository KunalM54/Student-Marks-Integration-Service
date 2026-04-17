package com.example.studentmarksintegrationservice.marksheet.service;

import com.example.studentmarksintegrationservice.marksheet.entity.Marksheet;
import com.example.studentmarksintegrationservice.marksheet.repository.MarksheetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MarksheetService {

    @Autowired
    private MarksheetRepository marksheetRepository;


    public List<Marksheet> createMarksheet(List<Marksheet> marksheet) {
        return marksheetRepository.saveAll(marksheet);
    }

    public Optional<Marksheet> findById(Long id) {
        return marksheetRepository.findById(id);
    }
}
