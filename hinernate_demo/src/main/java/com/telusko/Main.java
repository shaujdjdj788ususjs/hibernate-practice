package com.telusko;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
public class Main {
    public static void main(String[] args) {
        Laptop l1=new Laptop();
        //in this we have used laptop class bz to do
        // embeddable operation to create two class column into one single column
        l1.setBrand("Asus");
        l1.setModel("Rag");
        l1.setRam(16);

        Alien a1=new Alien();
     /* a1.setaid(101);
      a1.setAname("shamita");
      a1.setTech("Java");*/

        a1.setAid(106);
        a1.setAname("sudha");
        a1.setTech("Servlet");
        a1.setLaptop(l1);
       /* Configuration cfg = new Configuration();
        cfg.addAnnotatedClass(com.telusko.Alien.class);
        cfg.configure("hibernate.cfg.xml");*/

        //SessionFactory factory = cfg.buildSessionFactory();
        SessionFactory factory = new Configuration().
                addAnnotatedClass(com.telusko.Alien.class).
                configure().
                buildSessionFactory();//writing 3lines in 1 line
        Session session = factory.openSession();
        Transaction transaction= session.beginTransaction();
        session.persist(a1);
        transaction.commit();
       /*updating data we using session.merge(s1) here we are using transaction
         deleting session.remove() before this s1=session.find(Alien.class  */
        //session.find() and session.load() methods in this we are not using the 2 lines of transaction code
        session.close();
        factory.close();

    }
}