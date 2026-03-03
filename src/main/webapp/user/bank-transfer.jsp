<%-- 
    Document   : bank-transfer
    Created on : Nov 10, 2025, 8:13:08 PM
    Author     : quoct
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt" %>

<!DOCTYPE html>
<html>
<head>
    <title>Thanh toán Chuyển khoản</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/bootstrap.min.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <jsp:include page="header.jsp" />

    <div class="container mt-4">
        <div class="row justify-content-center">
            <div class="col-md-6">
                <div class="card">
                    <div class="card-header bg-primary text-white">
                        <h4 class="mb-0">Thông tin chuyển khoản</h4>
                    </div>
                    <div class="card-body text-center">
                        <p>Vui lòng quét mã QR hoặc chuyển khoản theo thông tin dưới đây:</p>
                        
                        <!-- THAY ẢNH QR CỦA BẠN VÀO ĐÂY -->
                        <img src="${pageContext.request.contextPath}/images/qr-code.png" class="img-fluid mb-3" style="max-width: 250px;" 
                             alt="QR Code Chuyển khoản (Hãy thay ảnh của bạn vào thư mục /images/qr-code.png)">
                        
                        <ul class="list-group list-group-flush text-start mb-3">
                            <li class="list-group-item">
                                <strong>Ngân hàng:</strong> MB Bank
                            </li>
                            <li class="list-group-item">
                                <strong>Chủ tài khoản:</strong> TRẦN THÁI
                            </li>
                            <li class="list-group-item">
                                <strong>Số tài khoản:</strong> 0979923347
                            </li>
                            <li class="list-group-item">
                                <strong class="text-danger">Số tiền cần thanh toán:</strong>
                                <h4 class="text-danger d-inline">
                                    <fmt:formatNumber value="${sessionScope.totalAmount}" type="number" groupingUsed="true" maxFractionDigits="0" /> VNĐ
                                </h4>
                            </li>
                            <li class="list-group-item">
                                <strong>Nội dung:</strong> ${sessionScope.receiverPhone}
                            </li>
                        </ul>
                        
                        <p class="text-muted">Sau khi hoàn tất chuyển khoản, vui lòng nhấn nút "Xác nhận đã thanh toán" ở dưới.</p>
                        
                        <!-- Form này sẽ gọi action="placeOrder" -->
                        <form action="${pageContext.request.contextPath}/OrderServlet" method="post">
                            <input type="hidden" name="action" value="placeOrder">
                            <button type="submit" class="btn btn-success btn-lg">
                                Xác nhận đã thanh toán
                            </button>
                        </form>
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
