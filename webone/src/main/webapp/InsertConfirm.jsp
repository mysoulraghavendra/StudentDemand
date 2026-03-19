<%@page import="com.app.dao.EmployeeOperations"%>
<%@page import="com.app.entity.Employee"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<form method="post" action="InsertConfirm.jsp">


<pre>


		Enter Name <input type="text" name="txt_name">
		
		Enter Salary <input type="text" name="txt_salary">
		
		
		<input type="submit" value="Insert">


</pre>




</form>
<hr/>



<%

	String name=request.getParameter("txt_name");
	double salary=Double.parseDouble(request.getParameter("txt_salary"));
	
	EmployeeOperations obj=new EmployeeOperations();
	
	int statusCode=obj.insertEmployee(name, salary);
	
	if(statusCode>0)
		{
		
		%>
		
		<jsp:include page="ShowEmployees.jsp"/>
		
		
		<%
		}


%>

</body>
</html>