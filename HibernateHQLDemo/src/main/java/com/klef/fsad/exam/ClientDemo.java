package com.klef.fsad.exam;

import java.util.Date;

import javax.management.Query;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class ClientDemo 
{
	public static void main(String[] args) 
	{
		insert();
		delete(1);
	}

	// INSERT
	public static void insert()
	{
		Session s = HibernateUtil.getSessionFactory().openSession();
		Transaction t = s.beginTransaction();

		Payment p = new Payment("Ram", new Date(), "SUCCESS", 2000, "CARD");

		s.save(p);

		t.commit();
		s.close();

		System.out.println("Inserted");
	}

	// DELETE USING HQL
	public static void delete(int id)
	{
		Session s = HibernateUtil.getSessionFactory().openSession();
		Transaction t = s.beginTransaction();

		Query q = s.createQuery("delete from Payment where id=:i");
		q.setParameter("i", id);

		int r = q.executeUpdate();

		t.commit();
		s.close();

		System.out.println("Deleted rows: " + r);
	}
}