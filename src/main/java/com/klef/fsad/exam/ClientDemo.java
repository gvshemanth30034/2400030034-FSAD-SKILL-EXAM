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

/* Insert Record */

Payment p1 = new Payment(1,"Hemanth","12-03-2026","Paid");
Payment p2 = new Payment(2,"Ojas","12-03-2026","Paid");
session.save(p1);
session.save(p2);
tx.commit();

System.out.println("Record Inserted");

/* Delete using HQL with Named Parameter */

session.beginTransaction();

Query q = session.createQuery("delete from Payment where id=:pid");

q.setParameter("pid",1);

int result = q.executeUpdate();

session.getTransaction().commit();

System.out.println("Record Deleted");

session.close();

}

}