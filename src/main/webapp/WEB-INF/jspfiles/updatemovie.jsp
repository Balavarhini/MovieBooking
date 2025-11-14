<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<html>
	<body>
<form action="updatemoviedetails" method="post">
MovieName:<input type="text" name="mname" value="${movie.movieName}"/><br><br>
Director:<input type="text" name="director" value="${movie.direction}"/><br><br>
Language:<select name="lang" value="${movie.language}">
	<option value="Tamil">Tamil</option>
	<option value="English">English</option>
	<option value="Hindi">Hindi</option>
	</select><br><br>
ReleaseDate:<input type="date" name="rdate" value="${movie.releaseDate}"/><br><br>
<input type="hidden" name="mid" value="${movie.movieId}"/>
<input type="submit" value="updatemovie Here">
</form>
</body>
	</html>
	
	