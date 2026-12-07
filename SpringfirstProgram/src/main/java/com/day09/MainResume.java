package com.day09;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainResume {

    public static void main(String[] args) {

        System.out.println("with spring approach");

        ApplicationContext context =
                new ClassPathXmlApplicationContext(
                        "com/day09/application-context.xml");

        student bean = context.getBean("studentData", student.class);

        System.out.println(bean);
    }
}