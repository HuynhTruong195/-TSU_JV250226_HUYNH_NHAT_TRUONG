<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: Truong
  Date: 8/13/2025
  Time: 9:04 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Food Management</title>
</head>
<body>
<h3>Food Management</h3>

<form action="${pageContext.request.contextPath}/foodController/search" method="get">
    <input type="search" name="keyword">
    <input type="submit" value="Search">
</form>
<table border="1">
    <thead>
    <tr>
        <th>No</th>
        <th>ID</th>
        <th>Name</th>
        <th>Ingredients</th>
        <th>Instructions</th>
        <th>PrepTime</th>
        <th>CookTime</th>
        <th>imagePath</th>
        <th>Status</th>
        <th>Action</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach items="${foods}" var="food" varStatus="loop">
    <tr>
        <td>${loop.index+1}</td>
        <td>${food.foodId}</td>
        <td>${food.foodName}</td>
        <td>${food.ingredients}</td>
        <td>${food.instructions}</td>
        <td>${food.prepTime}</td>
        <td>${food.cookTime}</td>
        <td><img src="${food.image}" width="100" height="100" alt="${food.foodName}"></td>
        <td>${food.status?"Đang Bán":"Ngừng Bán"}</td>
        <td>
            <a href="<%=request.getContextPath()%>/foodController/initUpdate?foodId=${food.foodId}">Update</a>
            <a href="<%=request.getContextPath()%>/foodController/delete?foodId=${food.foodId}">Delete</a>
        </td>

    </tr>
    </c:forEach>
    </tbody>
    <a href="<%=request.getContextPath()%>/foodController/initCreate">Create new Food</a>
</table>
</body>
</html>
