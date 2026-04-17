package com.example.studentmarksintegrationservice.Dto;

public class StudentMarksResponse {

    private Long id;
    private String name;
    private String address;
    private MarksDto marks;

    public StudentMarksResponse() {
    }

    public StudentMarksResponse(Long id, String name, String address, MarksDto marks) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.marks = marks;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public MarksDto getMarks() {
        return marks;
    }

    public void setMarks(MarksDto marks) {
        this.marks = marks;
    }
}
