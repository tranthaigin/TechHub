<%-- File: user/index.jsp (Đã cập nhật) --%>
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt" %>

<!DOCTYPE html>
<html lang="vi">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>TechHub - Trang chủ</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/bootstrap.min.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    </head>
    <body>

        <jsp:include page="header.jsp" />

        <div class="container mt-4"> <%-- Thêm class "container" và "mt-4" (lề trên) --%>
            <jsp:include page="banner.jsp" />
        </div>

        <div class="container mt-4">
            <h2>Sản phẩm nổi bật</h2>
            <div class="row">
                <c:forEach var="p" items="${products}">
                    <div class="col-md-3 mb-3">
                        <div class="card h-100">
                            <img src="${pageContext.request.contextPath}/uploads/${p.image}" class="card-img-top">

                            <div class="card-body d-flex flex-column">
                                <h5 class="card-title">${p.name}</h5>
                                <p class="card-text text-danger fw-bold">
                                    <fmt:formatNumber value="${p.price}" type="number" groupingUsed="true" maxFractionDigits="0" /> VNĐ
                                </p>

                                <%-- Đẩy nút xuống dưới cùng --%>
                                <div class="mt-auto">
                                    <a href="ProductServlet?action=detail&id=${p.productId}" class="btn btn-primary btn-sm">Chi tiết</a>

                                    <%-- Chỉ hiện nút "Thêm giỏ hàng" khi đã đăng nhập --%>
                                    <c:if test="${sessionScope.userId != null}">
                                        <a href="CartServlet?action=add&productId=${p.productId}" class="btn btn-success btn-sm">Thêm giỏ hàng</a>
                                    </c:if>
                                </div>
                            </div>
                        </div>
                    </div>
                </c:forEach>
            </div>
        </div>
        <jsp:include page="chatbot.jsp" />
        <jsp:include page="footer.jsp" />

        <script src="${pageContext.request.contextPath}/js/bootstrap.bundle.min.js"></script>
        <script src="${pageContext.request.contextPath}/js/main.js"></script>

    </body>
</html>