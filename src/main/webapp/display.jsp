<%@page import="spring_mvc01.dto.PilotDto"%>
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
<%List<PilotDto> o=(List<PilotDto>)request.getAttribute("msg");%>
<table border="">
<tr>
<th>email</th>
<th>password</th>
</tr>
<%for(PilotDto p:o){ %>
<tr>
<td><%=p.getEmail() %></td>
<td><%=p.getPassword() %></td>
</tr>
<%} %>
</table>
</body>
</html>