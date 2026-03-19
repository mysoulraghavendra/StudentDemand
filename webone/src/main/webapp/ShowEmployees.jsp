<%@page import="com.app.entity.Employee"%>
<%@page import="java.util.List"%>
<%@page import="com.app.dao.EmployeeOperations"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>



<%

	EmployeeOperations employeeOperations=new EmployeeOperations();

	List<Employee> employeess=employeeOperations.showRecords();

	for(Employee emp:employeess)
		{
		
	
		
		out.println(emp.getName()+"   "+emp.getSalary());
		
		out.println("<hr>");
		
		}

%>



</body>
</html>