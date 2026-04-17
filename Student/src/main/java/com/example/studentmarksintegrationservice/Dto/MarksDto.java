package com.example.studentmarksintegrationservice.Dto;

public class MarksDto {

    private Long studentId;
    private double sem1;
    private double sem2;
    private double sem3;
    private double sem4;

    public MarksDto() {
    }

    public MarksDto(Long studentId, double sem1, double sem2, double sem3, double sem4) {
        this.studentId = studentId;
        this.sem1 = sem1;
        this.sem2 = sem2;
        this.sem3 = sem3;
        this.sem4 = sem4;
    }

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public double getSem1() {
        return sem1;
    }

    public void setSem1(double sem1) {
        this.sem1 = sem1;
    }

    public double getSem2() {
        return sem2;
    }

    public void setSem2(double sem2) {
        this.sem2 = sem2;
    }

    public double getSem3() {
        return sem3;
    }

    public void setSem3(double sem3) {
        this.sem3 = sem3;
    }

    public double getSem4() {
        return sem4;
    }

    public void setSem4(double sem4) {
        this.sem4 = sem4;
    }
}
