package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class ClientDemo 
{
	public static void main(String[] args) 
	{
		Configuration cfg = new Configuration();
		cfg.configure("hibernate.cfg.xml");

		SessionFactory sf = cfg.buildSessionFactory();
		Session session = sf.openSession();

		Transaction tx = session.beginTransaction();

		// Insert Record
		Library l = new Library();
		l.setName("Java Book");
		l.setDescription("Programming");
		l.setDate("2026");
		l.setStatus("Available");

		session.persist(l);

		System.out.println("Record Inserted");

		// Delete Record by ID
		Library lib = session.get(Library.class,1);

		if(lib != null)
		{
			session.remove(lib);
			System.out.println("Record Deleted");
		}

		tx.commit();

		session.close();
		sf.close();
	}
}