<%@page import="java.time.LocalDateTime"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
	<%@ page isELIgnored="false" %>
	<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Help page</title>
</head>
<body>

	<h1>this is the help page</h1>
	<h1>created by Altamash khan</h1>

	<%
	/* String str = (String) request.getAttribute("name");
	Integer itr=(Integer) request.getAttribute("id");
	LocalDateTime local=(LocalDateTime)request.getAttribute("time"); */
	%>
	<h1> Developer name is ${name } </h1>
	<h1> Developer id is ${id }</h1>
	<h1> Modification time is ${time }</h1>
	<hr>
	<c:forEach var="item" items="${list}">
	
	<h1>${item }</h1>
	
	</c:forEach>
</body>
</html>