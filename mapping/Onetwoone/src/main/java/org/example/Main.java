package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {
    public static void main(String[] args) {

        Laptop l1=new Laptop();
        l1.setLid(1);
        l1.setBrand("Asus");
        l1.setModel("Rag");
        l1.setRam(16);

        Alien a1=new Alien();
        a1.setAid(106);
        a1.setAname("sudha");
        a1.setTech("Servlet");
        a1.setLaptop(l1);

        SessionFactory factory=new Configuration().
                addAnnotatedClass(org.example.Alien.class)
                .addAnnotatedClass(org.example.Laptop.class).
                configure().
                buildSessionFactory();
        Session session = factory.openSession();
        Transaction transaction= session.beginTransaction();

        session.persist(l1);
        session.persist(a1);
        transaction.commit();
        Alien a2=session.find(Alien.class,101);


        session.close();
        factory.close();
    }
}