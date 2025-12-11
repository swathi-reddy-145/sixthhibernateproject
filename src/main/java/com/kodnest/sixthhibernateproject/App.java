package com.kodnest.sixthhibernateproject;


import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App {
    public static void main(String[] args) {

        Course course1 = new Course("java");
        Course course2 = new Course("sql");
        Course course3 = new Course("dsa");

        KodnestStudent kodnestStudent = new KodnestStudent("omkar", "omkar@123", "786542");

        course1.setKodnestStudent(kodnestStudent);
        course2.setKodnestStudent(kodnestStudent);
        course3.setKodnestStudent(kodnestStudent);

        List<Course> courseList = new ArrayList<Course>();
        courseList.add(course1);
        courseList.add(course2);
        courseList.add(course3);

        kodnestStudent.setCourse(courseList);

        // Hibernate configuration
        Configuration cfg = new Configuration().configure("hibernate.cfg.xml");
        SessionFactory factory = cfg.buildSessionFactory();

        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        // Saving student also saves courses because of CascadeType.ALL
        session.save(kodnestStudent);

        tx.commit();
        session.close();
        factory.close();

        System.out.println("Data inserted successfully!");
    }
}