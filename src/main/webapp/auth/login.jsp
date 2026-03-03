<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Đăng nhập - TechHub</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/bootstrap.min.css">
    
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<div class="container mt-5" style="max-width: 400px;">
    <h3 class="text-center mb-4">Đăng nhập</h3>
    
    <c:if test="${not empty  errorMsg}"> 
        <div class="alert alert-danger">${errorMsg} </div>  
    </c:if>
    
    <form action="${pageContext.request.contextPath}/LoginLogoutServlet" method="post">
        <input type="hidden" name="action" value="login">
        <div class="mb-3">
            <label>Số điện thoại</label>
            <input type="text" name="phone" class="form-control" placeholder="Nhập số điện thoại" required>
        </div>
        <div class="mb-3">
            <label>Mật khẩu</label>
            <input type="password" name="password" class="form-control" placeholder="Nhập mật khẩu" required>
        </div>
        <button type="submit" class="btn btn-primary w-100">Đăng nhập</button>
    </form>
    <p class="mt-3 text-center">
        Chưa có tài khoản? <a href="${pageContext.request.contextPath}/auth/register.jsp">Đăng ký</a>
    </p>
</div>
<script src="${pageContext.request.contextPath}/js/bootstrap.bundle.min.js"></script>
        <script src="${pageContext.request.contextPath}/js/main.js"></script>
    </body>
</html>