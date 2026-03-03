<%-- 
    Document   : order-detail
    Created on : Nov 10, 2025, 9:47:34 PM
    Author     : quoct
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt" %>

<!DOCTYPE html>
<html>
<head>
    <title>Chi tiết Đơn hàng #${order.orderId}</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/bootstrap.min.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <jsp:include page="header.jsp" />

    <div class="container mt-4">
        <div class="d-flex justify-content-between align-items-center mb-3">
            <h2>Chi tiết Đơn hàng (Mã: ${order.orderId})</h2>
            <a href="OrderServlet" class="btn btn-outline-secondary">Quay lại danh sách</a>
        </div>
        
        <!-- HIỂN THỊ LÝ DO HỦY (NẾU CÓ) -->
        <c:if test="${not empty cancelReason}">
            <div class="alert ${cancelReason.cancelledBy == 'admin' ? 'alert-danger' : 'alert-warning'}">
                <h5 class="alert-heading">Đơn hàng đã bị hủy bởi ${cancelReason.cancelledBy == 'admin' ? 'Quản trị viên' : 'Bạn'}</h5>
                <p><strong>Lý do:</strong> ${cancelReason.reason}</p>
                <small>Vào lúc: <fmt:formatDate value="${cancelReason.createdAt}" pattern="HH:mm dd/MM/yyyy" /></small>
            </div>
        </c:if>

        <div class="row">
            <!-- Cột Thông tin khách hàng -->
            <div class="col-md-6">
                <h4>Thông tin nhận hàng</h4>
                <ul class="list-group list-group-flush mb-3">
                    <li class="list-group-item"><strong>Người nhận:</strong> ${order.receiverName}</li>
                    <li class="list-group-item"><strong>Số điện thoại:</strong> ${order.receiverPhone}</li>
                    <li class="list-group-item"><strong>Địa chỉ:</strong> ${order.shippingAddress}</li>
                    <li class="list-group-item"><strong>Thanh toán:</strong> ${order.paymentMethod}</li>
                    <li class="list-group-item"><strong>Trạng thái:</strong> ${order.status}</li>
                </ul>
            </div>

            <!-- Cột Tóm tắt sản phẩm -->
            <div class="col-md-6">
                <h4>Các sản phẩm đã đặt</h4>
                <table class="table">
                    <tbody>
                        <c:forEach var="detail" items="${orderDetails}">
                            <tr>
                                <td><img src="${pageContext.request.contextPath}/uploads/${detail.product.image}" width="50"></td>
                                <td>${detail.product.name} (x${detail.quantity})</td>
                                <td class="text-end">
                                    <fmt:formatNumber value="${detail.price * detail.quantity}" type="number" groupingUsed="true" maxFractionDigits="0" /> đ
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                    <tfoot>
                        <tr class="fw-bold fs-5">
                            <td colspan="2" class="text-end">Tổng cộng:</td>
                            <td class="text-danger text-end">
                                <fmt:formatNumber value="${order.totalAmount}" type="number" groupingUsed="true" maxFractionDigits="0" /> đ
                            </td>
                        </tr>
                    </tfoot>
                </table>
            </div>
        </div>
    </div>

    <jsp:include page="footer.jsp" />
    <script src="${pageContext.request.contextPath}/js/bootstrap.bundle.min.js"></script>
    <script src="${pageContext.request.contextPath}/js/main.js"></script>
</body>
</html>
