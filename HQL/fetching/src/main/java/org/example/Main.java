package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Arrays;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        SessionFactory factory = new Configuration().
                addAnnotatedClass(org.example.Laptop.class)
                .configure("hibernate.cfg.xml").
                buildSessionFactory();//writing 3lines in 1 line
        Session session = factory.openSession();
        //Transaction transaction= session.beginTransaction();
        //session.persist(l1); bz only we are fetching the data

        //HQL(hibernate query language
        //from Laptop --> is used to print all the datas in laptop
        /*Query query=session.createQuery("from Laptop where ram=32");
         here we are getting 2 data id 1 and 4 having same ram 32*/
       // Query query=session.createQuery("from Laptop where brand like 'Asus'");

        //if user input
        String brand="Asus";
       /* Query query=session.createQuery("from Laptop where brand like ?1");
       here we are getting entire row data of 2 laptops
       */
        Query query=session.createQuery("select model from Laptop where brand like ?1");
        query.setParameter(1,brand);
       /* List<Laptop> laptops=query.getResultList();
        Laptop l1=session.get(Laptop.class,3);
       these 2 lines are used to print entire data in the laptop database
        */
        List<Object[]> laptops=query.getResultList();
        //Laptop l1=session.get(Laptop.class,3);

        System.out.println(laptops);
        session.close();
        factory.close();
    }
}