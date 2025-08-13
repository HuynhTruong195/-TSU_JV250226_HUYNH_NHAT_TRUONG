<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%--
  Created by IntelliJ IDEA.
  User: Truong
  Date: 8/13/2025
  Time: 9:19 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Create Food</title>
</head>
<style>
    .error{
        color: red;
    }
</style>
<body>
<form:form modelAttribute="foodDto" action="${pageContext.request.contextPath}/foodController/create" method="post" enctype="multipart/form-data">
    <form:label path="foodName">Food Name</form:label> <br>
    <form:input path="foodName"/> <br>
    <form:errors path="foodName" cssClass="error"/> <br>

    <form:label path="ingredients">Ingredients</form:label> <br>
    <form:input path="ingredients"/> <br>
    <form:errors path="ingredients" cssClass="error"/> <br>

    <form:label path="instructions">Instructions</form:label> <br>
    <form:input path="instructions"/> <br>
    <form:errors path="instructions" cssClass="error"/> <br>

    <form:label path="prepTime">prep Time</form:label>
    <form:input type="number" path="prepTime"/>
    <form:errors path="prepTime" cssClass="error" /> <br>

    <form:label path="cookTime">Cook Time</form:label>
    <form:input type="number" path="cookTime" cssClass="error"/> <br>
    <form:errors path="cookTime" cssClass="error" /> <br>

    <form:label path="file">Image</form:label>
    <form:input path="file" type="file"/> <br>
    <form:errors path="file" cssClass="error"/> <br>

    <form:label path="status">Status</form:label>
        <form:radiobutton path="status" value="true" />Đang Bán <br>
        <form:radiobutton path="status"  value="false" />Ngừng Bán <br>

    <input type="submit" value="Create">
</form:form>
</body>
</html>
