package com.kiya;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String args[]) {
        //Student s1=null;
        Laptop l1=new Laptop();
        l1.setModel("HP");
        l1.setType("Elitebook");
        l1.setLid(101);

        Laptop l2=new Laptop();
        l2.setModel("Mac");
        l2.setType("Air");
        l2.setLid(102);

        Alien a1=new Alien();
        a1.setaId(2);
        a1.setaName("AlienIkki");
        a1.setLaptops(Arrays.asList(l1,l2));

        l1.setAlien(a1);
        l2.setAlien(a1);


        SessionFactory sf=new Configuration().addAnnotatedClass(Alien.class).addAnnotatedClass(Laptop.class).configure().buildSessionFactory();
        Session s=sf.openSession();

        Transaction tx=s.beginTransaction();
//        s1=s.get(Student.class,3);
//        s.remove(s1);
        s.persist(l1);
        s.persist(l2);
        s.persist(a1);



        tx.commit();
        sf.close();
        s.close();
        //System.out.println(a1);
    }
}
