package com.codegnan.app.javawebapp23052026.dao;

import java.util.List;

import com.codegnan.app.javawebapp23052026.entity.Employee;

public interface EmployeeDao {
	boolean save(Employee employee);
	Employee findByUsernameAndPassword(String username, String password);
	List<Employee> findAll();
}