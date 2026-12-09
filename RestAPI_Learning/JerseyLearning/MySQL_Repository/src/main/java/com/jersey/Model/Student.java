package com.jersey.Model;

import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class Student {
    private String studentName;
    private int rollNo;
    private int marks;

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }

    public String getStudentName() {
        return studentName;
    }

    public int getRollNo() {
        return rollNo;
    }

    public int getMarks() {
        return marks;
    }
}
