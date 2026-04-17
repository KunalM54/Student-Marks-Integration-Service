package com.example.studentmarksintegrationservice.marksheet.controller;

import com.example.studentmarksintegrationservice.marksheet.entity.Marksheet;
import com.example.studentmarksintegrationservice.marksheet.service.MarksheetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/marksheet")
public class MarksheetController {

    @Autowired
    private MarksheetService marksheetService;

    @PostMapping("/saveall")
    public List<Marksheet> createMarksheet(@RequestBody List<Marksheet> marksheet) {
        return marksheetService.createMarksheet(marksheet);
    }
    
    @GetMapping("/getmarks/{id}")
    public Optional<Marksheet> findById(@PathVariable Long id) {
        return marksheetService.findById(id);
    }
}
