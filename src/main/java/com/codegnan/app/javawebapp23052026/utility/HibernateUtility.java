package com.codegnan.app.javawebapp23052026.utility;


import org.hibernate.SessionFactory;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.springframework.stereotype.Component;

import com.codegnan.app.javawebapp23052026.entity.Credentials;
import com.codegnan.app.javawebapp23052026.entity.Employee;

@Component
public class HibernateUtility {
	private static SessionFactory sessionFactory;
	
	static {
		sessionFactory = new MetadataSources(new StandardServiceRegistryBuilder().build())             
                .addAnnotatedClass(Employee.class)
                .addAnnotatedClass(Credentials.class)
                .buildMetadata()                  
                .buildSessionFactory();
	}
	
	public static SessionFactory getSessionFactory() {
		return sessionFactory;
	}
}