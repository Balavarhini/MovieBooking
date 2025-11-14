<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<html>
	<body>
		<form action="insertUser" method="post">
		Email:<input type="email" name="email"/><br><br><form:errors path="user.email"/><br>
		Name:<input type="text" name="name"/><br><br> <form:errors path="user.name"/><br>
		Gender:<select name ="gender">
			<option value="male">Male</option>
			<option value="female">Female</option>
			</select><br><br>
		Location:<input type="text" name="location"/><br><br>
		Age:<input type="number" name="age"/><br><br> <form:errors path="user.age"/><br>
		Password:<input type="password" name="password"/><br><br><form:errors path="user.password"/><br>
		<input type="submit" value="Register Here"/>
		</form>
		</body>
	</html>