package com.srm.spring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class StudentMain {
    public static void main(String[] args) {
       ApplicationContext context =
                new ClassPathXmlApplicationContext("application.cfg.xml");

       Student student=context.getBean(Student.class);
        System.out.println(student);
        student.display();



    }
}
