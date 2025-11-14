<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>View Languages</title>
</head>
<body>
    <h1>Available Languages</h1>
    <ul>
        <c:forEach var="language" items="${lang}">
            <li>${language}</li>
        </c:forEach>
    </ul>
</body>
</html>