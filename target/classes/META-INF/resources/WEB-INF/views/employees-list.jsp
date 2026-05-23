<!DOCTYPE html>
<%@page import="com.codegnan.app.javawebapp23052026.entity.Employee"%>
<%@page import="java.util.List"%>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<%
		List<Employee> employeesList = (List) session.getAttribute("EMPLOYEESLIST");
	
		for (Employee employee : employeesList) {
	%>
			<%= employee %><br>
	<%
		}
	%>
</body>
</html>