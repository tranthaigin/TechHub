<%-- 
    Document   : phone-category
    Created on : Nov 10, 2025, 7:21:03 PM
    Author     : quoct
--%>

<%-- File: user/phone-category.jsp (File Mới) --%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt" %>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Điện thoại - TechHub</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/bootstrap.min.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <jsp:include page="header.jsp" />
    <div class="container mt-4">

        <!-- HÀNG MẪU: iPhone -->
        <h2>Điện thoại iPhone</h2>
        <hr>
        <div class="row">
            <c:forEach var="p" items="${iphoneList}">
                <%@ include file="_productCard.jsp" %>
            </c:forEach>
        </div>
        
        <!-- HÀNG MẪU: Samsung -->
        <h2 class="mt-5">Điện thoại Samsung</h2>
        <hr>
        <div class="row">
            <c:forEach var="p" items="${samsungList}">
                <%@ include file="_productCard.jsp" %>
            </c:forEach>
        </div>
        
        <!-- HÀNG MẪU: Oppo -->
        <h2 class="mt-5">Điện thoại Oppo</h2>
        <hr>
        <div class="row">
            <c:forEach var="p" items="${oppoList}">
                <%@ include file="_productCard.jsp" %>
            </c:forEach>
        </div>
        
        <!-- HÀNG MẪU: Realme -->
        <h2 class="mt-5">Điện thoại Realme</h2>
        <hr>
        <div class="row">
            <c:forEach var="p" items="${realmeList}">
                <%@ include file="_productCard.jsp" %>
            </c:forEach>
        </div>
        
        <!-- HÀNG MẪU: Khác -->
        <h2 class="mt-5">Các hãng khác</h2>
        <hr>
        <div class="row">
            <c:forEach var="p" items="${otherList}">
                <%@ include file="_productCard.jsp" %>
            </c:forEach>
        </div>
        
    </div>
    <jsp:include page="footer.jsp" />
    <script src="${pageContext.request.contextPath}/js/bootstrap.bundle.min.js"></script>
    <script src="${pageContext.request.contextPath}/js/main.js"></script>
</body>
</html>