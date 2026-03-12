package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        // I. Insert Record
        Service s = new Service();
        s.setId(1);
        s.setName("Vehicle Service");
        s.setDate("2026-03-12");
        s.setStatus("Pending");
        s.setDescription("Bus Maintenance");

        session.save(s);

        tx.commit();
        System.out.println("Record Inserted");

        // II. Update using HQL
        session.beginTransaction();

        String hql = "update Service set name=:n, status=:st where id=:i";

        Query q = session.createQuery(hql);
        q.setParameter("n","Updated Service");
        q.setParameter("st","Completed");
        q.setParameter("i",1);

        int result = q.executeUpdate();

        session.getTransaction().commit();

        System.out.println(result + " Record Updated");

        session.close();
        sf.close();
    }
}