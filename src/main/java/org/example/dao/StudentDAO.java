package org.example.dao;

import org.example.entity.AdharCard;
import org.example.entity.Student;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class StudentDAO {
    public  void AddStudent()
    {
        Session session = mySessionFactory.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        AdharDAO adharDAO = new AdharDAO();
        AdharCard c1 = adharDAO.AddAdhar();

        Student s1 = new Student();
        s1.setId(101);
        s1.setAge(24);
        s1.setName("Rohan");

        s1.setAdhar(c1);
        c1.setStudent(s1);

        session.persist(s1);
        tx.commit();
        session.close();
    }




}
