<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt" %>

<!DOCTYPE html>
<html>
    <head>
        <title>Giỏ hàng</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/bootstrap.min.css">

        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    </head>
    <body>
        <jsp:include page="/user/header.jsp" />
        <div class="container mt-4">
            <h2>Giỏ hàng của bạn</h2>

            <div class="d-flex justify-content-between mb-2">
                <h2></h2>   
                <div>
                    <a href="ProductServlet" class="btn btn-outline-primary">Quay về trang chủ</a>
                </div>
            </div>
            <c:if test="${empty cartItems}">
                <p>Giỏ hàng trống.</p>
                <a href="${pageContext.request.contextPath}/ProductServlet" class="btn btn-primary">Tiếp tục mua sắm</a>
            </c:if>
            <c:if test="${not empty cartItems}">
                <form action="CartItemServlet" method="post">
                    <input type="hidden" name="action" value="updateAll">
                    <table class="table table-bordered">
                        <thead>
                            <tr>
                                <th>Sản phẩm</th>
                                <th>Giá</th>
                                <th>Số lượng</th>
                                <th>Tổng</th>
                                <th>Hành động</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="item" items="${cartItems}">
                                <tr>
                                    <td>${item.product.name}</td>
                                    <td>
                                        <fmt:formatNumber value="${item.product.price}" type="number" groupingUsed="true" maxFractionDigits="0" /> VNĐ
                                    </td>
                                    <td>
                                        <input type="number" name="quantity_${item.id}" value="${item.quantity}" min="1" class="form-control">
                                    </td>
                                    <td>
                                        <fmt:formatNumber value="${item.quantity * item.product.price}" type="number" groupingUsed="true" maxFractionDigits="0" /> VNĐ
                                    </td>
                                    <td>
                                        <a href="CartServlet?action=remove&id=${item.id}" class="btn btn-danger btn-sm">Xóa</a>
                                    </td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                    <button type="submit" class="btn btn-success">Cập nhật giỏ hàng</button>
                    <a href="${pageContext.request.contextPath}/OrderServlet?action=checkout" class="btn btn-primary">Thanh toán</a>
                </form>
            </c:if>
        </div>
        <script src="${pageContext.request.contextPath}/js/bootstrap.bundle.min.js"></script>
        <script src="${pageContext.request.contextPath}/js/main.js"></script>
    </body>
</html>
