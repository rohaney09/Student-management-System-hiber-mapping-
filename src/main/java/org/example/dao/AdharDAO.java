package org.example.dao;

import org.example.entity.AdharCard;
import org.example.entity.Student;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class AdharDAO {
    public AdharCard AddAdhar(){

        Session session = mySessionFactory.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        AdharCard card = new AdharCard();

        card.setAdharno(123456789);
        card.setDob(12052001);

        session.persist(card);
        tx.commit();
        session.close();
        return card;
    }
}
