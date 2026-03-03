<%-- 
    Document   : order-success
    Created on : Nov 10, 2025, 8:13:52 PM
    Author     : quoct
--%>

<%-- File: user/order-success.jsp (File Mới) --%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt" %>

<!DOCTYPE html>
<html>
<head>
    <title>Đặt hàng thành công</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/bootstrap.min.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <jsp:include page="header.jsp" />

    <div class="container mt-4">
        <div class="row justify-content-center">
            <div class="col-md-8">
                <div class="card text-center">
                    <div class="card-header bg-success text-white">
                        <h2 class="mb-0">Đặt hàng thành công!</h2>
                    </div>
                    <div class="card-body">
                        <p class="lead">Cảm ơn bạn đã mua hàng tại TechHub. Đơn hàng của bạn đã được ghi nhận.</p>
                        <p>Chúng tôi sẽ liên hệ với bạn qua SĐT <strong>${order.receiverPhone}</strong> để xác nhận đơn hàng.</p>
                        <hr>
                        
                        <h4>Chi tiết đơn hàng (Mã: ${order.orderId})</h4>
                        <ul class="list-group list-group-flush text-start mb-3">
                            <li class="list-group-item">
                                <strong>Người nhận:</strong> ${order.receiverName}
                            </li>
                            <li class="list-group-item">
                                <strong>Địa chỉ:</strong> ${order.shippingAddress}
                            </li>
                            <li class="list-group-item">
                                <strong>Thanh toán:</strong> ${order.paymentMethod} (${order.status})
                            </li>
                        </ul>

                        <table class="table">
                            <thead>
                                <tr>
                                    <th>Sản phẩm</th>
                                    <th>Số lượng</th>
                                    <th>Giá</th>
                                    <th>Tổng</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach var="detail" items="${orderDetails}">
                                    <tr>
                                        <td>${detail.product.name}</td>
                                        <td>${detail.quantity}</td>
                                        <td><fmt:formatNumber value="${detail.price}" type="number" groupingUsed="true" maxFractionDigits="0" /> đ</td>
                                        <td><fmt:formatNumber value="${detail.price * detail.quantity}" type="number" groupingUsed="true" maxFractionDigits="0" /> đ</td>
                                    </tr>
                                </c:forEach>
                            </tbody>
                            <tfoot>
                                <tr class="fw-bold fs-5">
                                    <td colspan="3" class="text-end">Tổng cộng:</td>
                                    <td class="text-danger"><fmt:formatNumber value="${order.totalAmount}" type="number" groupingUsed="true" maxFractionDigits="0" /> đ</td>
                                </tr>
                            </tfoot>
                        </table>
                        
                        <hr>
                        <p class="fw-bold">Cần hỗ trợ? Liên hệ Admin qua Zalo: 0979923347 (Trần Thái)</p>
                        
                        <a href="${pageContext.request.contextPath}/ProductServlet" class="btn btn-primary">Tiếp tục mua sắm</a>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <jsp:include page="footer.jsp" />
    <script src="${pageContext.request.contextPath}/js/bootstrap.bundle.min.js"></script>
    <script src="${pageContext.request.contextPath}/js/main.js"></script>
</body>
</html>
