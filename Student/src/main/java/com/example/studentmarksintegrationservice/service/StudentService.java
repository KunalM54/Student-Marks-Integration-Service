package com.example.studentmarksintegrationservice.service;

import com.example.studentmarksintegrationservice.Dto.MarksDto;
import com.example.studentmarksintegrationservice.Dto.StudentMarksResponse;
import com.example.studentmarksintegrationservice.entity.Student;
import com.example.studentmarksintegrationservice.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private RestTemplate restTemplate;

    public List<Student> saveAllStudent(List<Student> students) {
        return studentRepository.saveAll(students);
    }

    public StudentMarksResponse getMarksheetById(Long id) {
        Student student = studentRepository.findById(id).orElseThrow();

        String url = "http://localhost:8081/marksheet/getmarks/" + id;

        MarksDto marks = restTemplate.getForObject(url, MarksDto.class);

        StudentMarksResponse response = new StudentMarksResponse();

        response.setId(student.getId());
        response.setName(student.getName());
        response.setAddress(student.getAddress());
        response.setMarks(marks);

        return response;
    }
}
