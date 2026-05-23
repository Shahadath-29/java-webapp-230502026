package com.codegnan.app.javawebapp23052026.service;

import java.util.List;

import org.springframework.stereotype.Component;

import com.codegnan.app.javawebapp23052026.dao.EmployeeDao;
import com.codegnan.app.javawebapp23052026.entity.Employee;

@Component
public class EmployeeServiceImpl implements EmployeeService {
	private EmployeeDao employeeDao;

	public EmployeeServiceImpl(EmployeeDao employeeDao) {
		this.employeeDao = employeeDao;
	}

	@Override
	public boolean signUp(Employee employee) {
		return employeeDao.save(employee);
	}
	
	@Override
	public Employee signIn(String username, String password) {
		return employeeDao.findByUsernameAndPassword(username, password);
	}

	@Override
	public List<Employee> generateEmployeesList() {
		return employeeDao.findAll();
	}
}