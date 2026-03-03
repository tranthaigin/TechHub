<%-- 
    Document   : _productCard
    Created on : Nov 10, 2025, 7:23:37 PM
    Author     : quoct
--%>
<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt" %>

<%-- 
    File này được gọi bên trong vòng lặp c:forEach
    Biến "p" (product) sẽ tự động được truyền vào
--%>
<div class="col-md-3 mb-3">
    <div class="card h-100">
        <img src="${pageContext.request.contextPath}/uploads/${p.image}" class="card-img-top">
        <div class="card-body d-flex flex-column">
            <h5 class="card-title">${p.name}</h5>
            <p class="card-text text-danger fw-bold">
                <fmt:formatNumber value="${p.price}" type="number" groupingUsed="true" maxFractionDigits="0" /> VNĐ
            </p>
            <div class="mt-auto">
                <a href="${pageContext.request.contextPath}/ProductServlet?action=detail&id=${p.productId}" class="btn btn-primary btn-sm">Chi tiết</a>
                <c:if test="${sessionScope.userId != null}">
                    <a href="${pageContext.request.contextPath}/CartServlet?action=add&productId=${p.productId}" class="btn btn-success btn-sm">Thêm giỏ hàng</a>
                </c:if>
            </div>
        </div>
    </div>
</div>