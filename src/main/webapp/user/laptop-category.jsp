<%-- 
    Document   : laptop-category
    Created on : Nov 10, 2025, 7:35:29 PM
    Author     : quoct
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt" %>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Laptop - TechHub</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/bootstrap.min.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <jsp:include page="header.jsp" />
    <div class="container mt-4">

        <h2>Laptop ASUS</h2><hr>
        <div class="row">
            <c:forEach var="p" items="${asusList}"><%@ include file="_productCard.jsp" %></c:forEach>
        </div>
        
        <h2 class="mt-5">Laptop Acer</h2><hr>
        <div class="row">
            <c:forEach var="p" items="${acerList}"><%@ include file="_productCard.jsp" %></c:forEach>
        </div>
        
        <h2 class="mt-5">Laptop HP</h2><hr>
        <div class="row">
            <c:forEach var="p" items="${hpList}"><%@ include file="_productCard.jsp" %></c:forEach>
        </div>
        
        <h2 class="mt-5">Laptop Lenovo</h2><hr>
        <div class="row">
            <c:forEach var="p" items="${lenovoList}"><%@ include file="_productCard.jsp" %></c:forEach>
        </div>
        
        <h2 class="mt-5">Laptop Dell</h2><hr>
        <div class="row">
            <c:forEach var="p" items="${dellList}"><%@ include file="_productCard.jsp" %></c:forEach>
        </div>
        
        <h2 class="mt-5">Các hãng khác</h2><hr>
        <div class="row">
            <c:forEach var="p" items="${otherList}"><%@ include file="_productCard.jsp" %></c:forEach>
        </div>
        
    </div>
    <jsp:include page="footer.jsp" />
    <script src="${pageContext.request.contextPath}/js/bootstrap.bundle.min.js"></script>
    <script src="${pageContext.request.contextPath}/js/main.js"></script>
</body>
</html>