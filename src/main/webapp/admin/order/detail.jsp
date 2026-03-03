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
    <jsp:include page="/user/header.jsp" />

    <div class="container mt-4">
        <div class="d-flex justify-content-between align-items-center">
            <h2>Chi tiết Đơn hàng (Mã: ${order.orderId})</h2>
            <a href="${pageContext.request.contextPath}/AdminOrderServlet" class="btn btn-outline-secondary">Quay lại danh sách</a>
        </div>
        <hr>

        <div class="row">
            <!-- Cột Thông tin khách hàng và sản phẩm -->
            <div class="col-md-8">
                <h4>Thông tin khách hàng</h4>
                <ul class="list-group list-group-flush mb-3">
                    <li class="list-group-item"><strong>Người nhận:</strong> ${order.receiverName}</li>
                    <li class="list-group-item"><strong>Số điện thoại:</strong> ${order.receiverPhone}</li>
                    <li class="list-group-item"><strong>Địa chỉ:</strong> ${order.shippingAddress}</li>
                </ul>

                <h4>Chi tiết sản phẩm</h4>
                <table class="table">
                    <tbody>
                        <c:forEach var="detail" items="${orderDetails}">
                            <tr>
                                <td><img src="${pageContext.request.contextPath}/uploads/${detail.product.image}" width="60" alt="${detail.product.name}"></td>
                                <td>${detail.product.name}</td>
                                <td>Số lượng: ${detail.quantity}</td>
                                <td><fmt:formatNumber value="${detail.price}" type="number" groupingUsed="true" maxFractionDigits="0" /> đ</td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
                
                <!-- 
                  KHỐI HIỂN THỊ LÝ DO (Đã được kiểm tra)
                -->
                <c:if test="${not empty cancelReason}">
                    <div class="alert ${cancelReason.cancelledBy == 'user' ? 'alert-warning' : 'alert-danger'}">
                        <h5 class="alert-heading">Lý do hủy/hoàn tiền (bởi ${cancelReason.cancelledBy == 'user' ? 'User' : 'Admin'}):</h5>
                        <p>${cancelReason.reason}</p>
                        <small>Vào lúc: <fmt:formatDate value="${cancelReason.createdAt}" pattern="HH:mm dd/MM/yyyy" /></small>
                    </div>
                </c:if>
                
            </div>

            <!-- Cột Cập nhật trạng thái (Admin) -->
            <div class="col-md-4">
                
                <!-- 
                  KHỐI LOGIC CHÍNH (Đã được kiểm tra)
                -->
                <c:choose>
                    <%-- 
                        LOGIC MỚI:
                        Nếu đơn đã Hủy, Hoàn tiền, hoặc Đã giao,
                        thì chỉ hiển thị trạng thái, KHÔNG hiển thị form cập nhật.
                    --%>
                    <c:when test="${order.status == 'Đã giao' || order.status == 'Đã hoàn tiền' || order.status.contains('Đã hủy')}">
                        <div class="card">
                            <div class="card-header">
                                Trạng thái cuối cùng
                            </div>
                            <div class="card-body">
                                 <div class="mb-3">
                                    <label class="form-label">Trạng thái:</label>
                                    <c:choose>
                                        <c:when test="${order.status.contains('Đã hủy')}">
                                            <span class="badge bg-danger fs-6">${order.status}</span>
                                        </c:when>
                                        <c:otherwise>
                                            <span class="badge bg-success fs-6">${order.status}</span>
                                        </c:otherwise>
                                    </c:choose>
                                </div>
                                <p class="text-muted">Đơn hàng này đã hoàn tất hoặc đã bị hủy. Không thể cập nhật trạng thái.</p>
                            </div>
                             <div class="card-footer text-center">
                                <strong>Tổng tiền: 
                                    <span class="text-danger fs-5">
                                        <fmt:formatNumber value="${order.totalAmount}" type="number" groupingUsed="true" maxFractionDigits="0" /> đ
                                    </span>
                                </strong>
                            </div>
                        </div>
                    </c:when>
                    
                    <%-- 
                        NGƯỢC LẠI: (Đơn còn 'Chờ xác nhận' hoặc 'Đang giao')
                        Hiển thị form cho Admin can thiệp.
                    --%>
                    <c:otherwise>
                        <div class="card">
                            <div class="card-header">
                                Cập nhật trạng thái
                            </div>
                            <div class="card-body">
                                <form action="AdminOrderServlet" method="post">
                                    <input type="hidden" name="action" value="updateStatus">
                                    <input type="hidden" name="orderId" value="${order.orderId}">
                                    
                                    <div class="mb-3">
                                        <label class="form-label">Trạng thái hiện tại:</label>
                                        <c:choose>
                                            <c:when test="${order.status == 'Chờ xác nhận'}">
                                                <span class="badge bg-warning text-dark fs-6">${order.status}</span>
                                            </c:when>
                                            <c:when test="${order.status == 'Đã thanh toán (Chờ xác nhận)'}">
                                                <span class="badge bg-info text-dark fs-6">${order.status}</span>
                                            </c:when>
                                            <c:otherwise>
                                                <span class="badge bg-primary fs-6">${order.status}</span>
                                            </c:otherwise>
                                        </c:choose>
                                    </div>
                                    
                                    <div class="mb-3">
                                        <label for="status" class="form-label">Đổi trạng thái thành:</label>
                                        <select name="status" id="status" class="form-select">
                                            <option value="Chờ xác nhận" ${order.status == 'Chờ xác nhận' ? 'selected' : ''}>Chờ xác nhận</option>
                                            <option value="Đã thanh toán (Chờ xác nhận)" ${order.status == 'Đã thanh toán (Chờ xác nhận)' ? 'selected' : ''}>Đã thanh toán (Chờ xác nhận)</option>
                                            <option value="Đã xác nhận" ${order.status == 'Đã xác nhận' ? 'selected' : ''}>Đã xác nhận</Hàm `getProductsByBrandAndCategory` sẽ tìm tất cả sản phẩm có `categoryId=3` VÀ có tên chứa (LIKE) chữ **"Sạc"**.
</option>
                                            <option value="Đang giao" ${order.status == 'Đang giao' ? 'selected' : ''}>Đang giao</option>
                                            <option value="Đã giao" ${order.status == 'Đã giao' ? 'selected' : ''}>Đã giao</option>
                                            <option value="Đã hủy (bởi Admin)" ${order.status == 'Đã hủy' ? 'selected' : ''}>Hủy đơn</option>
                                            <option value="Đã hoàn tiền" ${order.status == 'Đã hoàn tiền' ? 'selected' : ''}>Hoàn tiền</option>
                                        </select>
                                    </div>
                                    
                                    <!-- Thêm ô nhập lý do -->
                                    <div class="mb-3">
                                        <label class="form-label">(Tùy chọn) Lý do hủy/ghi chú:</label>
                                        <textarea name="cancelReason" class="form-control" rows="2" placeholder="Nhập lý do nếu hủy/hoàn tiền..."></textarea>
                                    </div>
                                    
                                    <button type="submit" class="btn btn-success w-100">Cập nhật</button>
                                </form>
                            </div>
                            <div class="card-footer text-center">
                                <strong>Tổng tiền: 
                                    <span class="text-danger fs-5">
                                        <fmt:formatNumber value="${order.totalAmount}" type="number" groupingUsed="true" maxFractionDigits="0" /> đ
                                    </span>
                                </strong>
                            </div>
                        </div>
                    </c:otherwise>
                </c:choose>
                
            </div>
        </div>
    </div>

    <jsp:include page="/user/footer.jsp" />
    <script src="${pageContext.request.contextPath}/js/bootstrap.bundle.min.js"></script>
    <script src="${pageContext.request.contextPath}/js/main.js"></script>
</body>
</html>