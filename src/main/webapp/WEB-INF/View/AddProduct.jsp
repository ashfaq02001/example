<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1" isELIgnored="false"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Add Product</title>
</head>
<body>
	<h1>Add Product</h1>
    <form action="Product?action=add" method="post">
        <label for="name">Name:</label>
        <input type="text" id="name" name="name" required>
        <label for="name">Description:</label>
        <input type="text" id="name" name="description" required>
        <label for="price">Price:</label>
        <input type="number" step="0.01" id="price" name="price" required>
        <input type="submit" value="Add Product">
    </form>
</body>
</html>