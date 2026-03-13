package com.klu.fsdexam.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.klu.fsdexam.entity.Department;

import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Department.class)
                .buildSessionFactory();

        Session session = factory.openSession();

        Transaction tx = session.beginTransaction();

        Department d = new Department("CSE","Computer Science","Active",new Date());

        session.persist(d);

        tx.commit();

        System.out.println("Inserted Successfully");

        Transaction tx2 = session.beginTransaction();

        Department del = session.get(Department.class,1);

        if(del!=null){
            session.remove(del);
            System.out.println("Deleted Successfully");
        }

        tx2.commit();

        session.close();
        factory.close();
    }
}
