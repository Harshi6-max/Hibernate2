package com.kodnest.ThirdHibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        Configuration con = new Configuration();
        con.configure("hibernate.cfg.xml");
        SessionFactory factory = con.buildSessionFactory();
        Session session = factory.openSession();
       Transaction transaction= session.beginTransaction();
       Student ref=session.get(Student.class, 1);
       
      if(ref!=null) {
    	 System.out.println(ref.id+" "+ref.name+" "+ref.marks+" "+ref.email);  
       }
       transaction.commit();
       session.close();
       factory.close();
       
    }
}
