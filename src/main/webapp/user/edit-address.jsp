<%-- 
    Document   : edit-address
    Created on : Nov 10, 2025, 9:49:13 PM
    Author     : quoct
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt" %>

<!DOCTYPE html>
<html>
<head>
    <title>Cập nhật địa chỉ Đơn hàng #${order.orderId}</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/bootstrap.min.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <jsp:include page="header.jsp" />

    <div class="container mt-4">
        <div class="row justify-content-center">
            <div class="col-md-7">
                <h2>Cập nhật thông tin nhận hàng (Mã ĐH: ${order.orderId})</h2>
                <p>Vui lòng cập nhật thông tin mới của bạn. Đơn hàng sẽ được cập nhật và quay về trạng thái "Chờ xác nhận".</p>
                
                <form action="OrderServlet" method="post">
                    <input type="hidden" name="action" value="updateAddress">
                    <input type="hidden" name="orderId" value="${order.orderId}">
                    
                    <div class="mb-3">
                        <label class="form-label">Người nhận</label>
                        <input type="text" name="receiverName" class="form-control" value="${order.receiverName}" required>
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Số điện thoại</label>
                        <input type="text" name="receiverPhone" class="form-control" value="${order.receiverPhone}" required>
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Địa chỉ giao hàng</label>
                        <textarea name="shippingAddress" class="form-control" required>${order.shippingAddress}</textarea>
                    </div>
                    
                    <button type="submit" class="btn btn-success">Lưu thay đổi</button>
                    <a href="OrderServlet" class="btn btn-secondary">Quay lại (Không sửa)</a>
                </form>
            </div>
        </div>
    </div>

    <jsp:include page="footer.jsp" />
    <script src="${pageContext.request.contextPath}/js/bootstrap.bundle.min.js"></script>
    <script src="${pageContext.request.contextPath}/js/main.js"></script>
</body>
</html>