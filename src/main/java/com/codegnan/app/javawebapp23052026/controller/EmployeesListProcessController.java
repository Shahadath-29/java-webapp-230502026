
package com.codegnan.app.javawebapp23052026.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.codegnan.app.javawebapp23052026.entity.Employee;
import com.codegnan.app.javawebapp23052026.service.EmployeeService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/employeeslist")
public class EmployeesListProcessController {
	private EmployeeService employeeService;
	
	private EmployeesListProcessController(EmployeeService employeeService) {
		this.employeeService = employeeService;
	}
	
	@GetMapping
	public String performEmployeesListOperation(HttpServletRequest request) {
		List<Employee> employeesList = employeeService.generateEmployeesList();
		
		HttpSession httpSession = request.getSession();
		httpSession.setAttribute("EMPLOYEESLIST", employeesList);
		
		return "employees-list";
	}
}