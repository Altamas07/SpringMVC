<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1>this is homepage</h1>
	<h1>called by home controller</h1>
	<h1>URL:/home</h1>
	<%
	String str = (String) request.getAttribute("name");
	Integer itr = (Integer) request.getAttribute("salary");
	Integer itr1 = (Integer) request.getAttribute("id");
	List<String> friend = (List<String>) request.getAttribute("fr");
	%>
	
	<h1>
		Name is
		<%=str%></h1>

	<h1>
		Salary is
		<%=itr%></h1>

	<h1>
		Id is
		<%=itr1%>
	</h1>
	<%
	for (String s :friend) {
	%>

	<h1><%=s%></h1>
	
	<%
	}
	%>

</body>
</html>