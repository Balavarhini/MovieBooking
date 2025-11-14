<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<html>
	<body>
		<form action="bookingmoviedetails" method="post">
		BookingId:<input type="text" name="bookingid"/><br><br>
		MovieId:<input type="text" name="movie_id" value="${movies.movieId}"/> <br><br>
		CustomerName:<input type="text" name="cusname"/><br><br>
		MobileNumber:<input type="number" name="mobilenumber"/><br><br>
		NumberofTickets:<input type="number" name ="numberofticket"/><br><br>
		BookDate:<input type="date" name="bookdate"/><br><br>
		ShowDate:<input type="date" name="showdate"/><br><br>
		MovieName:<input type="text" name="moviename" value="${movies.movieName}"/><br><br>
		<input type="submit" value="BookMovie Here"/>
		</form>
		</body>
	</html>
	