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

	int source=Integer.parseInt(request.getParameter("txt_source"));
	int target=Integer.parseInt(request.getParameter("txt_target"));

	double amount=Double.parseDouble(request.getParameter("txt_amount"));
	
	
	EmployeeOperations obj=new EmployeeOperations();
	
	
	int value=obj.amountTransfer(source, target, amount);
	
	
	if(value>0)
		{
		
			out.println("Transaction Success!");
		}
	else
		{
		
			out.println("Transaction Failed!");
		}



%>


</body>
</html>