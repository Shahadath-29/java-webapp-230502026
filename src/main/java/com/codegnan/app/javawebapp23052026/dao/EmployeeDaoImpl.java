package com.codegnan.app.javawebapp23052026.dao;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import com.codegnan.app.javawebapp23052026.entity.Employee;
import com.codegnan.app.javawebapp23052026.utility.HibernateUtility;

@Repository
public class EmployeeDaoImpl implements EmployeeDao {
	private EmployeeDaoImpl() {
		
	}
	@Override
	public boolean save(Employee employee) {
		boolean isSaved = true;

		SessionFactory sessionFactory = HibernateUtility.getSessionFactory();
		Session session = sessionFactory.openSession();
		Transaction transaction = session.beginTransaction();
		
		try {
			session.persist(employee);
		} catch(Exception ex) {
			isSaved = false;
			
			ex.printStackTrace();
		}

		transaction.commit();
		session.close();
		

		return isSaved;
	}
	
	@Override
	public Employee findByUsernameAndPassword(String username, String password) {
		Employee employee = null;
		
		SessionFactory sessionFactory = HibernateUtility.getSessionFactory();
		Session session = sessionFactory.openSession();

		String hqlQuery = "FROM Employee e WHERE e.credentials.username='" + username + "' AND e.credentials.password='" + password + "'";
		Query query = session.createQuery(hqlQuery, Employee.class);
		
		List<Employee> list = query.getResultList();
		if (!(list.isEmpty())) {
			Employee tempEmployee = list.get(0);
			
			employee = new Employee();
			employee.setEmployeeId(tempEmployee.getEmployeeId());
			employee.setFirstName(tempEmployee.getFirstName());
			employee.setLastName(tempEmployee.getLastName());
			employee.setDateOfBirth(tempEmployee.getDateOfBirth());
		}
		
		session.close();
		
		return employee;
	}
	
	@Override
	public List<Employee> findAll() {
		List<Employee> employeesList = new ArrayList();
		
		SessionFactory sessionFactory = HibernateUtility.getSessionFactory();
		Session session = sessionFactory.openSession();

		String hqlQuery = "FROM Employee";
		Query query = session.createQuery(hqlQuery, Employee.class);
		
		List<Employee> list = query.getResultList();
		employeesList.addAll(list);
		
		session.close();
		
		return employeesList;
	}
}