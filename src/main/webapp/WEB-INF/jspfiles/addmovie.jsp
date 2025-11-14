<%@page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<html>
	<body>
		<form action="insertMovie" method="post">
		MovieName:<input type="text" name="mname"/><br><br>
		Director:<input type="text" name="director"/><br><br>
		Language:<select name="lang" >
			<option value="Tamil">Tamil</option>
			<option value="English">Telugu</option>
			<option value="English">Malayalam</option>
			<option value="Hindi">Hindi</option>
			</select><br><br>	
		Release Date:<input type="date" name="rdate"/><br><br>
		<input type="hidden" name="mid"/>
		<input type="submit" value="AddMovie Here"/>
		</form>
		</body>
	</html>