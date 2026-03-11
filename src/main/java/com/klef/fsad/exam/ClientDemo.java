package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class ClientDemo {

public static void main(String[] args) {

SessionFactory sf = new Configuration().configure().buildSessionFactory();
Session session = sf.openSession();

session.beginTransaction();

Project p = new Project("Library System","Book Management","11-03-2026","Active");

session.save(p);

session.getTransaction().commit();

System.out.println("Record Inserted");

Project p1 = session.get(Project.class,1);

System.out.println("ID : "+p1.getId());
System.out.println("Name : "+p1.getName());

session.close();
sf.close();

}
}