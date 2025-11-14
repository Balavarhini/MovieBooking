<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib  uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
	<body>
		<table border="1px">

    <tr>
		<th>MovieName</th>
		<th>DirectorName</th>
		<th>Langauge</th>
		<th>ReleaseDate</th>
		</tr>
		<c:forEach items="${movie}" var="s">
			<tr>	
	<td>${s.movieName}</td>
	<td>${s.direction}</td>
	<td>${s.language}</td>
	<td>${s.releaseDate}</td>
	<td><a href="bookmovie?id=${s.movieId}">Bookmovie</a></td>
	</tr>
	</c:forEach>
</table>
</body>
</html>