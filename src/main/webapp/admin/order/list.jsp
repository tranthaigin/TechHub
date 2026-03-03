<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt" %>

<!DOCTYPE html>
<html>
<head>
    <title>Quản lý Đơn hàng</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/bootstrap.min.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <jsp:include page="/user/header.jsp" />

    <div class="container mt-4">
        
        <!-- NÚT QUAY LẠI NẰM Ở ĐÂY -->
        <div class="d-flex justify-content-between align-items-center mb-3">
            <h2>Quản lý Đơn hàng</h2>
            <a href="${pageContext.request.contextPath}/ProductServlet" class="btn btn-outline-secondary">
                Quay lại Shop
            </a>
        </div>
        
        <div class="table-responsive">
            <table class="table table-bordered table-striped table-hover">
                <thead class="table-dark">
                    <tr>
                        <th>Mã ĐH</th>
                        <th>Ngày đặt</th>
                        <th>Người nhận</th>
                        <th>Số điện thoại</th>
                        <th>Tổng tiền</th>
                        <th>Thanh toán</th>
                        <th>Trạng thái</th>
                        <th>Hành động</th>
                    </tr>
                </thead>
                <tbody>
                <c:forEach var="o" items="${orders}">
                    <tr>
                        <td>${o.orderId}</td>
                        <td><fmt:formatDate value="${o.orderDate}" pattern="HH:mm dd/MM/yyyy" /></td>
                        <td>${o.receiverName}</td>
                        <td>${o.receiverPhone}</td>
                        <td><fmt:formatNumber value="${o.totalAmount}" type="number" groupingUsed="true" maxFractionDigits="0" /> đ</td>
                        <td>${o.paymentMethod}</td>
                        <td>
                            <%-- Hiển thị trạng thái với màu --%>
                            <c:choose>
                                <c:when test="${o.status == 'Đã hủy' || o.status == 'Đã hoàn tiền' || o.status.contains('Đã hủy')}">
                                    <span class="badge bg-danger">${o.status}</span>
                                </c:when>
                                <c:when test="${o.status == 'Đã giao'}">
                                    <span class="badge bg-success">${o.status}</span>
                                </c:when>
                                <c:otherwise>
                                    <span class="badge bg-warning text-dark">${o.status}</span>
                                </c:otherwise>
                            </c:choose>
                        </td>
                        <td>
                            <a href="AdminOrderServlet?action=detail&id=${o.orderId}" class="btn btn-primary btn-sm">Xem chi tiết</a>
                        </td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </div>
    </div>

    <jsp:include page="/user/footer.jsp" />
    <script src="${pageContext.request.contextPath}/js/bootstrap.bundle.min.js"></script>
    <script src="${pageContext.request.contextPath}/js/main.js"></script>
</body>
</html>