package com.example.studentmarksintegrationservice.controller;

import com.example.studentmarksintegrationservice.Dto.StudentMarksResponse;
import com.example.studentmarksintegrationservice.entity.Student;
import com.example.studentmarksintegrationservice.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping("/saveall")
    private List<Student> saveStudentList(@RequestBody List<Student> students) {
        return studentService.saveAllStudent(students);
    }

    @GetMapping("/getstudentmarks/{id}")
    private StudentMarksResponse getMarksheetById(@PathVariable Long id) {
        return studentService.getMarksheetById(id);
    }
}
