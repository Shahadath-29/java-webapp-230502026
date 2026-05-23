package com.codegnan.app.javawebapp23052026.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.codegnan.app.javawebapp23052026.entity.Credentials;
import com.codegnan.app.javawebapp23052026.entity.Employee;
import com.codegnan.app.javawebapp23052026.service.EmployeeService;

import jakarta.servlet.http.HttpServletRequest;

@Controller
@RequestMapping("/signup")
public class SignUpProcessController {
	private EmployeeService employeeService;
	
	private SignUpProcessController(EmployeeService employeeService) {
		this.employeeService = employeeService;
	}
	
	@GetMapping
	public String getSignUpForm() {
		return "employee-signup-form";
	}
	
	@PostMapping
	public String performSignUpOperation(@ModelAttribute Employee employee, @ModelAttribute Credentials credentials) {
		String viewName = "";	
		employee.setCredentials(credentials);
		
		boolean isEmployeeSaved = employeeService.signUp(employee);
		if (isEmployeeSaved) {
			viewName = "employee-signup-success";
		} else {
			viewName = "employee-signup-failure";
		}
		
		return viewName;
	}
}