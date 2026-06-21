package com.telusko;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Arrays;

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

        Laptop l3 =new Laptop();
        l3.setLid(3);
        l3.setBrand("Apple");
        l3.setModel("Macbook");
        l3.setRam(8);

        Alien a1=new Alien();
        a1.setAid(106);
        a1.setAname("sudha");
        a1.setTech("Servlet");

        Alien a2 =new Alien();
        a2.setAid(102);
        a2.setAname("harsh");
        a2.setTech("python");


        Alien a3 =new Alien();
        a3.setAid(103);
        a3.setAname("kiran");
        a3.setTech("AI");

        a1.setLaptop((Arrays.asList(l1, l2)));
        a2.setLaptop((Arrays.asList(l2, l3)));
        a3.setLaptop((Arrays.asList(l1)));

       l1.setAlien(Arrays.asList(a1,a3));
        l2.setAlien(Arrays.asList(a1,a2));
        l3.setAlien(Arrays.asList(a2));

        SessionFactory factory = new Configuration().
                addAnnotatedClass(com.telusko.Alien.class).
                addAnnotatedClass(com.telusko.Laptop.class)
                .configure("hibernate.cfg.xml").
                buildSessionFactory();//writing 3lines in 1 line
        Session session = factory.openSession();
        Transaction transaction= session.beginTransaction();
        session.persist(l1);
        session.persist(l2);
        session.persist(l3);
        session.persist(a1);
        session.persist(a2);
        session.persist(a3);
        transaction.commit();

        Alien a5=session.find(Alien.class,102);
        System.out.println(a5);

        factory.close();
        session.close();

    }
}