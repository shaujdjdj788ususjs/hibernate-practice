package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //for egerlazy we need to change in Alien.java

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



        a1.setLaptop((Arrays.asList(l1, l2)));
        a2.setLaptop((Arrays.asList(l2, l3)));


        SessionFactory factory = new Configuration().
                addAnnotatedClass(org.example.Alien.class).
                addAnnotatedClass(org.example.Laptop.class)
                .configure("hibernate.cfg.xml").
                buildSessionFactory();//writing 3lines in 1 line
        Session session = factory.openSession();
        Transaction transaction= session.beginTransaction();
        session.persist(l1);
        session.persist(l2);
        session.persist(l3);
        session.persist(a1);
        session.persist(a2);
        transaction.commit();

        factory.close();
        Session session1=factory.openSession();
        Alien a5=session.find(Alien.class,101);
       // System.out.println(a5);
        session1.close();
        session.close();
    }
}