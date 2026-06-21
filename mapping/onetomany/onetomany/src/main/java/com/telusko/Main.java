package com.telusko;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Arrays;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Laptop l1=new Laptop();
        l1.setLid(1);
        l1.setBrand("Asus");
        l1.setModel("Rag");
        l1.setRam(16);
        Laptop l2=new Laptop();
        l2.setLid(2);
        l2.setBrand("Dell");
        l2.setModel("XPS");
        l2.setRam(32);

        Alien a1=new Alien();
        a1.setAid(106);
        a1.setAname("sudha");
        a1.setTech("Servlet");
        a1.setLaptop((Arrays.asList(l1,l2)));
        l1.setAlien(a1);
        l2.setAlien(a1);

        SessionFactory factory = new Configuration().
                addAnnotatedClass(com.telusko.Alien.class).
                addAnnotatedClass(com.telusko.Laptop.class)
                .configure("hibernate.cfg.xml").
                buildSessionFactory();//writing 3lines in 1 line
        Session session = factory.openSession();
        Transaction transaction= session.beginTransaction();
        session.persist(l1);
        session.persist(l2);
        session.persist(a1);
        transaction.commit();

        factory.close();
        session.close();

    }
}