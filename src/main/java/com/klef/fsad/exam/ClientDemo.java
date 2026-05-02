package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        // INSERT RECORD
        Service s = new Service();
        session.persist(s);

        System.out.println("Record Inserted Successfully");

        // UPDATE RECORD USING HQL NAMED PARAMETERS
        String hql = "update Service set status = :st, description = :desc where name = :nm";

        Query query = session.createQuery(hql);
        query.setParameter("st", "Completed");
        query.setParameter("desc", "Repair finished");
        query.setParameter("nm", "Prasoona");

        int rows = query.executeUpdate();

        System.out.println(rows + " record(s) updated successfully");

        tx.commit();
        session.close();
    }
}