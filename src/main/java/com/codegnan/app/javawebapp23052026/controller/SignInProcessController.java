package com.codegnan.app.javawebapp23052026.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.codegnan.app.javawebapp23052026.entity.Employee;
import com.codegnan.app.javawebapp23052026.service.EmployeeService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/signin")
public class SignInProcessController {
	private EmployeeService employeeService;
	
	private SignInProcessController(EmployeeService employeeService) {
		this.employeeService = employeeService;
	}
	
	@GetMapping
	public String getSignInForm() {
		return "employee-signin-form";
	}
	
	@PostMapping
	public String performSignInOperation(@RequestParam("uname") String userName,@RequestParam("lpass") String loginPassword,HttpSession httpSession) {
		String viewName = "";
		
		
		
		Employee employee = employeeService.signIn(userName, loginPassword);
		if (employee != null) {
			String name = employee.getFirstName() + " " + employee.getLastName();
			httpSession.setAttribute("NAME", name);
			viewName = "employee-signin-success";
		} else {
			viewName = "employee-signin-failure";
		}
		
		return viewName;
	}
}