package com.klu.fsad.demo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import com.klu.fsad.entity.Vehicle;

import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Vehicle.class)
                .buildSessionFactory();

        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        // INSERT
        Vehicle v = new Vehicle();
        v.setName("Car");
        v.setDescription("Electric Car");
        v.setStatus("Available");
        v.setDate(new Date());

        session.persist(v);

        // UPDATE (by ID)
        Vehicle existing = session.get(Vehicle.class, v.getId());
        if (existing != null) {
            existing.setStatus("Sold");
            session.merge(existing);
        }

        tx.commit();
        session.close();
        factory.close();

        System.out.println("Insert & Update Done");
    }
}
