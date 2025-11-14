<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
pageEncoding="ISO-8859-1"%>
<%@ taglib  uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page import="java.util.*"%>
<html>
	<body>
		<table border="1px">
<c:forEach items="${movie}" var="m">	
    <tr><th>MovieId</th>
		<th>MovieName</th>
		<th>DirectorName</th>
		<th>Langauge</th>12
		<th>ReleaseDate</th>
		</tr>	
	<td><c:out value="${m.movieId}"/></td>
	<td><c:out value="${m.movieName}"/></td>
	<td><c:out value="${m.direction}"/></td>
	<td><c:out value="${m.language}"/></td>
	<td><c:out value="${m.releaseDate}"/></td>
	<td> <a href="updatemovie?id=${m.movieId}">Update</a>|<a href="deletemovie?id=${m.movieId}">Delete</a></td>
	</tr>
</c:forEach>
</table>
</body>
</html>