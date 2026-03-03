<%-- 
    Document   : accessory-category
    Created on : Nov 10, 2025, 7:22:55 PM
    Author     : quoct
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt" %>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Phụ kiện - TechHub</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/bootstrap.min.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <jsp:include page="header.jsp" />
    <div class="container mt-4">

        <h2>Sạc dự phòng</h2><hr>
        <div class="row">
            <c:forEach var="p" items="${sacList}"><%@ include file="_productCard.jsp" %></c:forEach>
        </div>
        
        <h2 class="mt-5">Bàn phím</h2><hr>
        <div class="row">
            <c:forEach var="p" items="${phimList}"><%@ include file="_productCard.jsp" %></c:forEach>
        </div>
        
        <h2 class="mt-5">Chuột</h2><hr>
        <div class="row">
            <c:forEach var="p" items="${chuotList}"><%@ include file="_productCard.jsp" %></c:forEach>
        </div>
        
        <h2 class="mt-5">Tai nghe</h2><hr>
        <div class="row">
            <c:forEach var="p" items="${ngheList}"><%@ include file="_productCard.jsp" %></c:forEach>
        </div>
        
        <h2 class="mt-5">Phụ kiện khác</h2><hr>
        <div class="row">
            <c:forEach var="p" items="${otherList}"><%@ include file="_productCard.jsp" %></c:forEach>
        </div>
        
    </div>
    <jsp:include page="footer.jsp" />
    <script src="${pageContext.request.contextPath}/js/bootstrap.bundle.min.js"></script>
    <script src="${pageContext.request.contextPath}/js/main.js"></script>
</body>
</html>