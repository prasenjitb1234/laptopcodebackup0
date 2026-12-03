package com.student.StudentHiber;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.student.StudentHiber.entity.Student;

public class App {
    public static void main(String[] args) {
        // Create configuration and add annotated class
        Configuration cfg = new Configuration()
                .configure("hibernate.cfg.xml") // This file must be in src/main/resources
                .addAnnotatedClass(Student.class);

        // Build session factory
        SessionFactory sessionFactory = cfg.buildSessionFactory();

        // Open session
        Session session = sessionFactory.openSession();

        try {
            // Begin transaction
            session.beginTransaction();

            // Create student object
            Student student = new Student();
            student.setName("Prasenjit");

            // Save student to DB
            session.persist(student);

            // Commit transaction
            session.getTransaction().commit();

            System.out.println(" Student saved successfully: " + student);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Cleanup
            session.close();
            sessionFactory.close();
        }
    }
}
