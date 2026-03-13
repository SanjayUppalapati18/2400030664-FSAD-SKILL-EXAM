package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {

        Configuration cfg = new Configuration().configure();
        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        // Insert record
        Project p = new Project();
        p.setName("AI System");
        p.setDescription("AI Based Project");
        p.setDate(new Date());
        p.setStatus("Active");

        session.save(p);
        tx.commit();

        int pid = p.getId();
        System.out.println("Inserted Project ID: " + pid);

        // View record by ID
        Project pr = session.get(Project.class, pid);

        System.out.println("Project Name: " + pr.getName());
        System.out.println("Description: " + pr.getDescription());
        System.out.println("Status: " + pr.getStatus());

        session.close();
        sf.close();
    }
}