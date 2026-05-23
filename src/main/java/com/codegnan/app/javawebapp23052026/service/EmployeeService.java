package com.codegnan.app.javawebapp23052026.service;

import java.util.List;

import com.codegnan.app.javawebapp23052026.entity.Employee;

public interface EmployeeService {
	boolean signUp(Employee employee);
	Employee signIn(String username, String password);
	List<Employee> generateEmployeesList();
}