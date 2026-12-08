package com.kiya;

import jakarta.persistence.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Arrays;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String args[]) {
        //Student s1=null;
        Laptop l1=new Laptop();
        l1.setModel("Apple");
        l1.setType("Macbook Pro");
        l1.setLid(109);


        SessionFactory sf=new Configuration().addAnnotatedClass(Alien.class).addAnnotatedClass(Laptop.class).configure().buildSessionFactory();
        Session s=sf.openSession();

        Transaction tx=s.beginTransaction();
//        s1=s.get(Student.class,3);
//        s.remove(s1);
        //s.persist(l1);
        tx.commit();
        String str="Apple";
        Query q=s.createQuery("select type from Laptop l where model=?1");
        q.setParameter(1,str);
        List<String> laptops=q.getResultList();
        System.out.println(laptops);


//        Laptop l2=s.get(Laptop.class,105);
//        System.out.println(l2);
        sf.close();
        s.close();
        //System.out.println(a1);
    }
}
