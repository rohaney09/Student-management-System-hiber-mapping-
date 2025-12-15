package org.example.dao;

import org.example.entity.AdharCard;
import org.example.entity.Course;
import org.example.entity.Project;
import org.example.entity.Student;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class mySessionFactory {
    public static SessionFactory getSessionFactory() {
        SessionFactory factory = new Configuration()
                .addAnnotatedClass(Student.class)
                .addAnnotatedClass(AdharCard.class)
                .addAnnotatedClass(Course.class)
                .addAnnotatedClass(Project.class)
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();
        return factory;
    }
}
