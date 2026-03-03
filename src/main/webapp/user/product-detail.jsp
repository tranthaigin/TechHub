<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt" %>
<!DOCTYPE html>
<html>
<head>
    <title>Chi tiết sản phẩm</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/bootstrap.min.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    
    <!-- 1. THÊM HEADER -->
    <jsp:include page="header.jsp" />

    <div class="container mt-4">
        <h2>${product.name}</h2>
        <div class="row">
            <!-- Cột ảnh sản phẩm -->
            <div class="col-md-6">
                <c:if test="${not empty product.image}">
                    <img src="${pageContext.request.contextPath}/uploads/${product.image}" class="img-fluid rounded border">
                </c:if>
            </div>
            
            <!-- Cột thông tin và nút -->
            <div class="col-md-6">
                
                <!-- SỬA LỖI GIÁ: Thêm định dạng fmt -->
                <h4 class="text-danger fw-bold">
                    <fmt:formatNumber value="${product.price}" type="number" groupingUsed="true" maxFractionDigits="0" /> VNĐ
                </h4>
                
                <p><strong>Kho:</strong> ${product.stock}</p>
                <p><strong>Mô tả:</strong> ${product.description}</p>
                
                <div class="mt-4">
                    <!-- SỬA LỖI LINK: Trỏ về CartServlet -->
                    <c:if test="${sessionScope.userId != null}">
                        <a href="${pageContext.request.contextPath}/CartServlet?action=add&productId=${product.productId}" class="btn btn-success btn-lg">Thêm giỏ hàng</a>
                    </c:if>
                    
                    <!-- SỬA LỖI 404: Trỏ về ProductServlet -->
                    <a href="${pageContext.request.contextPath}/ProductServlet" class="btn btn-outline-secondary btn-lg">Quay lại</a>
                </div>
            </div>
        </div>
    </div>

    <!-- 2. THÊM FOOTER -->
    <jsp:include page="footer.jsp" />
    
    <!-- 3. THÊM JAVASCRIPT -->
    <script src="${pageContext.request.contextPath}/js/bootstrap.bundle.min.js"></script>
    <script src="${pageContext.request.contextPath}/js/main.js"></script>
</body>
</html>