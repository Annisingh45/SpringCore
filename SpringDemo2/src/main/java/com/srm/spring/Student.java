package com.srm.spring;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Student {
     @Value("100")
    private int studentId;
     @Value("Anni")
    private  String studentName;
     @Value("anni@gmail.com")
    private String studentEmail;

    public Student() {
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getStudentEmail() {
        return studentEmail;
    }

    public void setStudentEmail(String studentEmail) {
        this.studentEmail = studentEmail;
    }
    public void display(){
        System.out.println("StudentId: "+studentId);
        System.out.println("StudentName: "+studentName);
        System.out.println("StudentEmail: "+studentEmail);
    }

}
