package com.srm.spring;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SpringConfig {

    @Bean
    public Student studentId(){
        Student student=new Student();
        student.setStudentId(404);
        student.setStudentName("Aryan");
        student.setStudentEmail("aryan@gmail.com");

        return student;
    }

}
